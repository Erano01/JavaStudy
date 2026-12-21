package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool;

import java.io.IOException;
import java.io.Reader;

import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.pool.ObjectPool;

// Client -> Commons Pool dokümanındaki ReaderUtil örneği
// Her okumada yeni buffer yaratmak yerine havuzdan ödünç alır, işi bitince geri verir.
public class ReaderUtil {

    private final ObjectPool<StringBuffer> pool;

    public ReaderUtil(ObjectPool<StringBuffer> pool) {
        this.pool = pool;
    }

    public String readToString(Reader in) throws IOException {
        StringBuffer buf = null;
        try (in) {
            buf = pool.borrowObject();
            for (int c = in.read(); c != -1; c = in.read()) {
                buf.append((char) c);
            }
            return buf.toString();
        } catch (IOException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Unable to borrow buffer from pool", e);
        } finally {
            // Hata olsa bile geri verilmeli, yoksa havuz zamanla tükenir
            if (buf != null) {
                try {
                    pool.returnObject(buf);
                } catch (Exception e) {
                    // gerçekte de yutulur
                }
            }
        }
    }
}
