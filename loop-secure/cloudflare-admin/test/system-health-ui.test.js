import assert from 'node:assert/strict';
import test from 'node:test';
import {HTML,JS,CSS} from '../src/assets.js';

test('System Health & Recovery is reachable from the existing dashboard navigation',()=>{
 assert.match(HTML,/data-view="system-health"/);
 assert.match(HTML,/id="system-health-view"/);
 assert.match(JS,/system-health/);
});

test('unconfigured integrations and disabled repair are not presented as active',()=>{
 assert.match(HTML,/SMS provider not configured/i);
 assert.match(HTML,/Backup schedule not configured/i);
 assert.match(HTML,/Automatic code repair disabled/i);
});

test('storage scan is explicitly dry-run only',()=>{
 assert.match(JS,/\/admin\/maintenance/);
 assert.match(JS,/dry_run\s*:\s*true/);
 assert.doesNotMatch(JS,/dry_run\s*:\s*false/);
});

test('health page has scoped responsive styles',()=>{
 assert.match(CSS,/\.health-grid/);
 assert.match(CSS,/@media/);
});
