package com.claro.ran360.bff.common.audit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Dev/placeholder {@link AuditService}: logs at debug level instead of
 * writing to Trackdb. This makes the G17 gap explicit rather than silent —
 * it does NOT claim compliance with the Trackdb audit-trail requirement.
 *
 * TODO(AUDIT-G17): wire to Trackdb sink — store all inputs as JSON per §7.g.
 * Replace (or conditionally swap, e.g. via a Spring profile) this bean with
 * a real implementation once the Trackdb integration is owned.
 */
@Service
public class NoOpAuditService implements AuditService {

    private static final Logger log = LoggerFactory.getLogger(NoOpAuditService.class);

    @Override
    public void recordInputs(String actionName, String payloadAsJson) {
        log.debug("[AUDIT-G17 stub, not persisted to Trackdb] action={} inputs={}", actionName, payloadAsJson);
    }
}
