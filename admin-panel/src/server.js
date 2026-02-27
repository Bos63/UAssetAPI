import express from 'express';
import cors from 'cors';
import path from 'path';
import { fileURLToPath } from 'url';
import { nanoid } from 'nanoid';

const app = express();
const port = process.env.PORT || 8080;
const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

app.use(cors());
app.use(express.json());
app.use(express.static(path.join(__dirname, '..', 'public')));

const keys = new Map();

app.post('/api/admin/keys', (req, res) => {
  const { note } = req.body;
  const key = `UAG-${nanoid(18)}`;
  keys.set(key, { active: true, note: note || '', createdAt: new Date().toISOString() });
  res.json({ key });
});

app.get('/api/admin/keys', (_req, res) => {
  res.json({ keys: [...keys.entries()].map(([key, meta]) => ({ key, ...meta })) });
});

app.post('/api/admin/keys/:key/toggle', (req, res) => {
  const item = keys.get(req.params.key);
  if (!item) {
    return res.status(404).json({ error: 'Key bulunamadı' });
  }
  item.active = !item.active;
  keys.set(req.params.key, item);
  res.json({ key: req.params.key, active: item.active });
});

app.post('/api/validate', (req, res) => {
  const key = req.body?.key;
  const item = key ? keys.get(key) : null;
  if (!item || !item.active) {
    return res.status(401).json({ valid: false });
  }
  return res.json({ valid: true });
});

app.listen(port, () => {
  console.log(`UAssetGUI key panel running on :${port}`);
});
