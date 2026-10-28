package main

import "testing"

func TestParseDump(t *testing.T) {
	for _, tc := range []struct {
		name, dump string
		rx, tx, hs int64
		endpoint   string
	}{
		{"Empty", "", 0, 0, 0, "—"},
		{"SinglePeer", "rx_bytes=10\ntx_bytes=20\nlast_handshake_time_sec=100\nendpoint=192.0.2.1:51820\n", 10, 20, 100, "192.0.2.1:51820"},
		{"MultiplePeers", "rx_bytes=10\ntx_bytes=20\nlast_handshake_time_sec=100\nendpoint=192.0.2.1:51820\nrx_bytes=30\ntx_bytes=40\nlast_handshake_time_sec=0\nendpoint=192.0.2.2:51820\n", 40, 60, 100, "192.0.2.1:51820"},
		{"Malformed", "rx_bytes=bad\ntx_bytes=-5\nlast_handshake_time_sec=bad\nendpoint=\nerrno=0\n", 0, 0, 0, "—"},
		{"MalformedAfterValid", "rx_bytes=10\nrx_bytes=bad\ntx_bytes=20\ntx_bytes=-5\nlast_handshake_time_sec=100\nlast_handshake_time_sec=bad\n", 10, 20, 100, "—"},
		{"NewerHandshake", "last_handshake_time_sec=100\nlast_handshake_time_sec=200\nlast_handshake_time_sec=150\n", 0, 0, 200, "—"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			rx, tx, hs, endpoint := parseDump(tc.dump)
			if rx != tc.rx || tx != tc.tx || hs != tc.hs || endpoint != tc.endpoint {
				t.Fatalf("got (%d, %d, %d, %q), want (%d, %d, %d, %q)", rx, tx, hs, endpoint, tc.rx, tc.tx, tc.hs, tc.endpoint)
			}
		})
	}
}
