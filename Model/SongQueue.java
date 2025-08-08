
package Model;

import java.time.LocalDateTime;


public class SongQueue {
      private int queueId;
      private Songs song;
      private LocalDateTime queueAt;

    public SongQueue(int queueId, Songs song, LocalDateTime queueAt) {
        this.queueId = queueId;
        this.song = song;
        this.queueAt = queueAt;
    }

    public int getQueueId() {
        return queueId;
    }

    public void setQueueId(int queueId) {
        this.queueId = queueId;
    }


    public Songs getSong() {
        return song;
    }

    public void setSong(Songs song) {
        this.song = song;
    }

    public LocalDateTime getQueueAt() {
        return queueAt;
    }

    public void setQueueAt(LocalDateTime queueAt) {
        this.queueAt = queueAt;
    }

}
