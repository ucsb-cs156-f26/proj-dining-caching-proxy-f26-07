package edu.ucsb.cs156.diningcachingproxy.collections;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.stereotype.Repository;

/** Mongo repository ("collection") for {@link CachedResponse} documents. */
@Repository
public interface CachedResponseRepository extends MongoRepository<CachedResponse, String> {
  Optional<CachedResponse> findByRequestPath(String requestPath);

  /**
   * Atomically increments the hit count of the cached response for {@code requestPath} with a
   * single Mongo {@code $inc}, so concurrent cache hits can't overwrite each other's increments the
   * way a read-modify-{@code save()} would.
   */
  @Update("{ '$inc' : { 'hitCount' : 1 } }")
  void findAndIncrementHitCountByRequestPath(String requestPath);
}
