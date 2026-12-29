// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A kind of resource that carries tags. <code>HFBucket</code> (S3 key/value tags in its spec) and
 * app templates (catalog categories) are deliberately not here.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TaggedKind implements ToQueryParam {
    /** The value {@code "container_app"}. */
    public static final TaggedKind CONTAINER_APP =
            new TaggedKind("container_app", Value.CONTAINER_APP);

    /** The value {@code "managed_postgresql"}. */
    public static final TaggedKind MANAGED_POSTGRESQL =
            new TaggedKind("managed_postgresql", Value.MANAGED_POSTGRESQL);

    /** The value {@code "kv_cache"}. */
    public static final TaggedKind KV_CACHE = new TaggedKind("kv_cache", Value.KV_CACHE);

    /** The value {@code "rabbitmq"}. */
    public static final TaggedKind RABBITMQ = new TaggedKind("rabbitmq", Value.RABBITMQ);

    /** The value {@code "virtual_machine"}. */
    public static final TaggedKind VIRTUAL_MACHINE =
            new TaggedKind("virtual_machine", Value.VIRTUAL_MACHINE);

    /** The value {@code "airflow"}. */
    public static final TaggedKind AIRFLOW = new TaggedKind("airflow", Value.AIRFLOW);

    /** The value {@code "nextflow"}. */
    public static final TaggedKind NEXTFLOW = new TaggedKind("nextflow", Value.NEXTFLOW);

    /** The value {@code "app_instance"}. */
    public static final TaggedKind APP_INSTANCE =
            new TaggedKind("app_instance", Value.APP_INSTANCE);

    /** The value {@code "compute_dock"}. */
    public static final TaggedKind COMPUTE_DOCK =
            new TaggedKind("compute_dock", Value.COMPUTE_DOCK);

    /** The value {@code "backup_target"}. */
    public static final TaggedKind BACKUP_TARGET =
            new TaggedKind("backup_target", Value.BACKUP_TARGET);

    /** The value {@code "saved_query"}. */
    public static final TaggedKind SAVED_QUERY = new TaggedKind("saved_query", Value.SAVED_QUERY);

    /** The value {@code "secret"}. */
    public static final TaggedKind SECRET = new TaggedKind("secret", Value.SECRET);

    /** The value {@code "managed_postgresql_user"}. */
    public static final TaggedKind MANAGED_POSTGRESQL_USER =
            new TaggedKind("managed_postgresql_user", Value.MANAGED_POSTGRESQL_USER);

    /** The value {@code "virtual_machine_user"}. */
    public static final TaggedKind VIRTUAL_MACHINE_USER =
            new TaggedKind("virtual_machine_user", Value.VIRTUAL_MACHINE_USER);

    private static final Map<String, TaggedKind> constants =
            Map.ofEntries(
                    Map.entry("container_app", CONTAINER_APP),
                    Map.entry("managed_postgresql", MANAGED_POSTGRESQL),
                    Map.entry("kv_cache", KV_CACHE),
                    Map.entry("rabbitmq", RABBITMQ),
                    Map.entry("virtual_machine", VIRTUAL_MACHINE),
                    Map.entry("airflow", AIRFLOW),
                    Map.entry("nextflow", NEXTFLOW),
                    Map.entry("app_instance", APP_INSTANCE),
                    Map.entry("compute_dock", COMPUTE_DOCK),
                    Map.entry("backup_target", BACKUP_TARGET),
                    Map.entry("saved_query", SAVED_QUERY),
                    Map.entry("secret", SECRET),
                    Map.entry("managed_postgresql_user", MANAGED_POSTGRESQL_USER),
                    Map.entry("virtual_machine_user", VIRTUAL_MACHINE_USER));

    private final String value;
    private final Value variant;

    private TaggedKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TaggedKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TaggedKind of(String value) {
        TaggedKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TaggedKind(value, Value._UNKNOWN);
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
                    "unknown TaggedKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TaggedKind && Objects.equals(value, ((TaggedKind) o).value);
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
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code MANAGED_POSTGRESQL} constant. */
        MANAGED_POSTGRESQL,
        /** The {@code KV_CACHE} constant. */
        KV_CACHE,
        /** The {@code RABBITMQ} constant. */
        RABBITMQ,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code NEXTFLOW} constant. */
        NEXTFLOW,
        /** The {@code APP_INSTANCE} constant. */
        APP_INSTANCE,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code BACKUP_TARGET} constant. */
        BACKUP_TARGET,
        /** The {@code SAVED_QUERY} constant. */
        SAVED_QUERY,
        /** The {@code SECRET} constant. */
        SECRET,
        /** The {@code MANAGED_POSTGRESQL_USER} constant. */
        MANAGED_POSTGRESQL_USER,
        /** The {@code VIRTUAL_MACHINE_USER} constant. */
        VIRTUAL_MACHINE_USER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code MANAGED_POSTGRESQL} constant. */
        MANAGED_POSTGRESQL,
        /** The {@code KV_CACHE} constant. */
        KV_CACHE,
        /** The {@code RABBITMQ} constant. */
        RABBITMQ,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code NEXTFLOW} constant. */
        NEXTFLOW,
        /** The {@code APP_INSTANCE} constant. */
        APP_INSTANCE,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code BACKUP_TARGET} constant. */
        BACKUP_TARGET,
        /** The {@code SAVED_QUERY} constant. */
        SAVED_QUERY,
        /** The {@code SECRET} constant. */
        SECRET,
        /** The {@code MANAGED_POSTGRESQL_USER} constant. */
        MANAGED_POSTGRESQL_USER,
        /** The {@code VIRTUAL_MACHINE_USER} constant. */
        VIRTUAL_MACHINE_USER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
