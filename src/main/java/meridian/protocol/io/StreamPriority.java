package meridian.protocol.io;

/**
 * The QUIC stream priority of a stream.
 * Lower urgency values indicate higher priority. Incremental streams may be
 * interleaved with other streams at the same urgency level.
 *
 * @param urgency     The urgency level, from 0 (highest priority) to {@link Byte#MAX_VALUE}.
 *                    This is the quiche urgency range, which is wider than the RFC 9218 range of 0 to 7.
 * @param incremental Whether this stream's data can be interleaved with other streams, as the RFC 9218 incremental parameter
 */
public record StreamPriority(int urgency, boolean incremental) {
    public StreamPriority {
        if (urgency < 0 || urgency > Byte.MAX_VALUE) {
            throw new IllegalArgumentException("urgency " + urgency + " is out of range (0-" + Byte.MAX_VALUE + ")");
        }
    }
}
