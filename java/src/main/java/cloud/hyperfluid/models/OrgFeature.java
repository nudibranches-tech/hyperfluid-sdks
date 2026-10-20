// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The per-org sellable feature entitlements.
 *
 * <p>Every variant maps 1:1 onto a [<code>ConsoleConfigFeatureFlag</code>] variant — the
 * deployment-wide Helm flag stays the kill switch and the org entitlement decides within it (<code>
 * effective = global AND org</code>). Deployment-posture flags (<code>ShowMarketing</code>, <code>
 * ShowDemoBanner</code>, <code>VaubanPreview</code>) deliberately have no counterpart here: they
 * are unauthenticated-bootstrap state, not entitlements.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OrgFeature implements ToQueryParam {
    /** The value {@code "airflow_enabled"}. */
    public static final OrgFeature AIRFLOW_ENABLED =
            new OrgFeature("airflow_enabled", Value.AIRFLOW_ENABLED);

    /** The value {@code "sapience_agent_enabled"}. */
    public static final OrgFeature SAPIENCE_AGENT_ENABLED =
            new OrgFeature("sapience_agent_enabled", Value.SAPIENCE_AGENT_ENABLED);

    /** The value {@code "sapience_resources_enabled"}. */
    public static final OrgFeature SAPIENCE_RESOURCES_ENABLED =
            new OrgFeature("sapience_resources_enabled", Value.SAPIENCE_RESOURCES_ENABLED);

    /** The value {@code "ontology_enabled"}. */
    public static final OrgFeature ONTOLOGY_ENABLED =
            new OrgFeature("ontology_enabled", Value.ONTOLOGY_ENABLED);

    /** The value {@code "alerting_enabled"}. */
    public static final OrgFeature ALERTING_ENABLED =
            new OrgFeature("alerting_enabled", Value.ALERTING_ENABLED);

    /** The value {@code "model_serving_enabled"}. */
    public static final OrgFeature MODEL_SERVING_ENABLED =
            new OrgFeature("model_serving_enabled", Value.MODEL_SERVING_ENABLED);

    /** The value {@code "ci_farm_enabled"}. */
    public static final OrgFeature CI_FARM_ENABLED =
            new OrgFeature("ci_farm_enabled", Value.CI_FARM_ENABLED);

    /** The value {@code "kafka_enabled"}. */
    public static final OrgFeature KAFKA_ENABLED =
            new OrgFeature("kafka_enabled", Value.KAFKA_ENABLED);

    /** The value {@code "scheduled_queries_enabled"}. */
    public static final OrgFeature SCHEDULED_QUERIES_ENABLED =
            new OrgFeature("scheduled_queries_enabled", Value.SCHEDULED_QUERIES_ENABLED);

    /** The value {@code "compute_docks_enabled"}. */
    public static final OrgFeature COMPUTE_DOCKS_ENABLED =
            new OrgFeature("compute_docks_enabled", Value.COMPUTE_DOCKS_ENABLED);

    /** The value {@code "model_catalog_enabled"}. */
    public static final OrgFeature MODEL_CATALOG_ENABLED =
            new OrgFeature("model_catalog_enabled", Value.MODEL_CATALOG_ENABLED);

    /** The value {@code "nextflow_enabled"}. */
    public static final OrgFeature NEXTFLOW_ENABLED =
            new OrgFeature("nextflow_enabled", Value.NEXTFLOW_ENABLED);

    /** The value {@code "virtual_machines_enabled"}. */
    public static final OrgFeature VIRTUAL_MACHINES_ENABLED =
            new OrgFeature("virtual_machines_enabled", Value.VIRTUAL_MACHINES_ENABLED);

    /** The value {@code "container_command_override_enabled"}. */
    public static final OrgFeature CONTAINER_COMMAND_OVERRIDE_ENABLED =
            new OrgFeature(
                    "container_command_override_enabled", Value.CONTAINER_COMMAND_OVERRIDE_ENABLED);

    private static final Map<String, OrgFeature> constants =
            Map.ofEntries(
                    Map.entry("airflow_enabled", AIRFLOW_ENABLED),
                    Map.entry("sapience_agent_enabled", SAPIENCE_AGENT_ENABLED),
                    Map.entry("sapience_resources_enabled", SAPIENCE_RESOURCES_ENABLED),
                    Map.entry("ontology_enabled", ONTOLOGY_ENABLED),
                    Map.entry("alerting_enabled", ALERTING_ENABLED),
                    Map.entry("model_serving_enabled", MODEL_SERVING_ENABLED),
                    Map.entry("ci_farm_enabled", CI_FARM_ENABLED),
                    Map.entry("kafka_enabled", KAFKA_ENABLED),
                    Map.entry("scheduled_queries_enabled", SCHEDULED_QUERIES_ENABLED),
                    Map.entry("compute_docks_enabled", COMPUTE_DOCKS_ENABLED),
                    Map.entry("model_catalog_enabled", MODEL_CATALOG_ENABLED),
                    Map.entry("nextflow_enabled", NEXTFLOW_ENABLED),
                    Map.entry("virtual_machines_enabled", VIRTUAL_MACHINES_ENABLED),
                    Map.entry(
                            "container_command_override_enabled",
                            CONTAINER_COMMAND_OVERRIDE_ENABLED));

    private final String value;
    private final Value variant;

    private OrgFeature(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OrgFeature holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OrgFeature of(String value) {
        OrgFeature constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OrgFeature(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown OrgFeature: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OrgFeature && Objects.equals(value, ((OrgFeature) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code AIRFLOW_ENABLED} constant. */
        AIRFLOW_ENABLED,
        /** The {@code SAPIENCE_AGENT_ENABLED} constant. */
        SAPIENCE_AGENT_ENABLED,
        /** The {@code SAPIENCE_RESOURCES_ENABLED} constant. */
        SAPIENCE_RESOURCES_ENABLED,
        /** The {@code ONTOLOGY_ENABLED} constant. */
        ONTOLOGY_ENABLED,
        /** The {@code ALERTING_ENABLED} constant. */
        ALERTING_ENABLED,
        /** The {@code MODEL_SERVING_ENABLED} constant. */
        MODEL_SERVING_ENABLED,
        /** The {@code CI_FARM_ENABLED} constant. */
        CI_FARM_ENABLED,
        /** The {@code KAFKA_ENABLED} constant. */
        KAFKA_ENABLED,
        /** The {@code SCHEDULED_QUERIES_ENABLED} constant. */
        SCHEDULED_QUERIES_ENABLED,
        /** The {@code COMPUTE_DOCKS_ENABLED} constant. */
        COMPUTE_DOCKS_ENABLED,
        /** The {@code MODEL_CATALOG_ENABLED} constant. */
        MODEL_CATALOG_ENABLED,
        /** The {@code NEXTFLOW_ENABLED} constant. */
        NEXTFLOW_ENABLED,
        /** The {@code VIRTUAL_MACHINES_ENABLED} constant. */
        VIRTUAL_MACHINES_ENABLED,
        /** The {@code CONTAINER_COMMAND_OVERRIDE_ENABLED} constant. */
        CONTAINER_COMMAND_OVERRIDE_ENABLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AIRFLOW_ENABLED} constant. */
        AIRFLOW_ENABLED,
        /** The {@code SAPIENCE_AGENT_ENABLED} constant. */
        SAPIENCE_AGENT_ENABLED,
        /** The {@code SAPIENCE_RESOURCES_ENABLED} constant. */
        SAPIENCE_RESOURCES_ENABLED,
        /** The {@code ONTOLOGY_ENABLED} constant. */
        ONTOLOGY_ENABLED,
        /** The {@code ALERTING_ENABLED} constant. */
        ALERTING_ENABLED,
        /** The {@code MODEL_SERVING_ENABLED} constant. */
        MODEL_SERVING_ENABLED,
        /** The {@code CI_FARM_ENABLED} constant. */
        CI_FARM_ENABLED,
        /** The {@code KAFKA_ENABLED} constant. */
        KAFKA_ENABLED,
        /** The {@code SCHEDULED_QUERIES_ENABLED} constant. */
        SCHEDULED_QUERIES_ENABLED,
        /** The {@code COMPUTE_DOCKS_ENABLED} constant. */
        COMPUTE_DOCKS_ENABLED,
        /** The {@code MODEL_CATALOG_ENABLED} constant. */
        MODEL_CATALOG_ENABLED,
        /** The {@code NEXTFLOW_ENABLED} constant. */
        NEXTFLOW_ENABLED,
        /** The {@code VIRTUAL_MACHINES_ENABLED} constant. */
        VIRTUAL_MACHINES_ENABLED,
        /** The {@code CONTAINER_COMMAND_OVERRIDE_ENABLED} constant. */
        CONTAINER_COMMAND_OVERRIDE_ENABLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
