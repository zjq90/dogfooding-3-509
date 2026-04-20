const crypto = require('crypto');

if (!globalThis.crypto) {
  globalThis.crypto = {
    getRandomValues: function(arr) {
      const bytes = crypto.randomBytes(arr.length);
      for (let i = 0; i < arr.length; i++) {
        arr[i] = bytes[i];
      }
      return arr;
    },
    randomUUID: function() {
      return crypto.randomUUID();
    }
  };
}

require('./node_modules/vite/bin/vite.js');
