package com.claro.ran360.bff.common.audit;

/**
 * Seam for the Trackdb audit trail required by the architecture standard
 * (every option/action must be audited, with all inputs stored as JSON).
 *
 * TODO(AUDIT-G17): wire to Trackdb sink — store all inputs as JSON per §7.g.
 * No module should call Trackdb directly; go through this interface so the
 * real sink can be dropped in later without touching call sites.
 */
public interface AuditService {

    /**
     * Records that {@code actionName} was invoked with {@code payloadAsJson}.
     *
     * @param actionName    the audited action/option, e.g. a controller
     *                      operation name
     * @param payloadAsJson all inputs for that action, already serialized as
     *                      JSON
     */
    void recordInputs(String actionName, String payloadAsJson);
}
