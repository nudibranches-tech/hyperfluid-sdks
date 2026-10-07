// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PatchAirflowConnectionRequest {
    @JsonProperty("bucket_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketRef = JsonField.missing();

    @JsonProperty("catalog")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> catalog = JsonField.missing();

    @JsonProperty("managed_postgresql_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> managedPostgresqlRef = JsonField.missing();

    @JsonProperty("permission_level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PermissionLevel> permissionLevel = JsonField.missing();

    @JsonProperty("takeover_challenge")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> takeoverChallenge = JsonField.missing();

    @JsonProperty("trino_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trinoRef = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchAirflowConnectionRequest() {}

    private PatchAirflowConnectionRequest(Builder builder) {
        this.bucketRef = builder.bucketRef;
        this.catalog = builder.catalog;
        this.managedPostgresqlRef = builder.managedPostgresqlRef;
        this.permissionLevel = builder.permissionLevel;
        this.takeoverChallenge = builder.takeoverChallenge;
        this.trinoRef = builder.trinoRef;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchAirflowConnectionRequest}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.bucketRef = bucketRef;
        builder.catalog = catalog;
        builder.managedPostgresqlRef = managedPostgresqlRef;
        builder.permissionLevel = permissionLevel;
        builder.takeoverChallenge = takeoverChallenge;
        builder.trinoRef = trinoRef;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bucket_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketRef() {
        return bucketRef.asOptional();
    }

    /**
     * Travels with <code>trino_ref</code>, never alone: a target edit replaces the whole payload
     * (see the <code>PATCH</code> handler), so changing the catalog of a Trino connection names its
     * dock again in the same request. The console form reads both back from the projection, so it
     * always has them to send.
     *
     * <p>Same charset as the create body's, and checked for the same reason.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> catalog() {
        return catalog.asOptional();
    }

    /**
     * The {@code managed_postgresql_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> managedPostgresqlRef() {
        return managedPostgresqlRef.asOptional();
    }

    /**
     * The {@code permission_level} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PermissionLevel> permissionLevel() {
        return permissionLevel.asOptional();
    }

    /**
     * A collision challenge copied from the current safe projection. The controller consumes it
     * once after its own final observation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> takeoverChallenge() {
        return takeoverChallenge.asOptional();
    }

    /**
     * The {@code trino_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trinoRef() {
        return trinoRef.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PatchAirflowConnectionRequest that = (PatchAirflowConnectionRequest) o;
        return Objects.equals(bucketRef, that.bucketRef)
                && Objects.equals(catalog, that.catalog)
                && Objects.equals(managedPostgresqlRef, that.managedPostgresqlRef)
                && Objects.equals(permissionLevel, that.permissionLevel)
                && Objects.equals(takeoverChallenge, that.takeoverChallenge)
                && Objects.equals(trinoRef, that.trinoRef)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketRef,
                catalog,
                managedPostgresqlRef,
                permissionLevel,
                takeoverChallenge,
                trinoRef,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchAirflowConnectionRequest{"
                + "bucketRef="
                + bucketRef
                + ", catalog="
                + catalog
                + ", managedPostgresqlRef="
                + managedPostgresqlRef
                + ", permissionLevel="
                + permissionLevel
                + ", takeoverChallenge="
                + takeoverChallenge
                + ", trinoRef="
                + trinoRef
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchAirflowConnectionRequest}. */
    public static final class Builder {
        private JsonField<String> bucketRef = JsonField.missing();
        private JsonField<String> catalog = JsonField.missing();
        private JsonField<String> managedPostgresqlRef = JsonField.missing();
        private JsonField<PermissionLevel> permissionLevel = JsonField.missing();
        private JsonField<UUID> takeoverChallenge = JsonField.missing();
        private JsonField<String> trinoRef = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bucket_ref} property.
         *
         * @param bucketRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketRef(String bucketRef) {
            this.bucketRef = JsonField.ofNullable(bucketRef);
            return this;
        }

        /**
         * Travels with <code>trino_ref</code>, never alone: a target edit replaces the whole
         * payload (see the <code>PATCH</code> handler), so changing the catalog of a Trino
         * connection names its dock again in the same request. The console form reads both back
         * from the projection, so it always has them to send.
         *
         * <p>Same charset as the create body's, and checked for the same reason.
         *
         * @param catalog the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder catalog(String catalog) {
            this.catalog = JsonField.ofNullable(catalog);
            return this;
        }

        /**
         * The {@code managed_postgresql_ref} property.
         *
         * @param managedPostgresqlRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedPostgresqlRef(String managedPostgresqlRef) {
            this.managedPostgresqlRef = JsonField.ofNullable(managedPostgresqlRef);
            return this;
        }

        /**
         * The {@code permission_level} property.
         *
         * @param permissionLevel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionLevel(PermissionLevel permissionLevel) {
            this.permissionLevel = JsonField.ofNullable(permissionLevel);
            return this;
        }

        /**
         * A collision challenge copied from the current safe projection. The controller consumes it
         * once after its own final observation.
         *
         * @param takeoverChallenge the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder takeoverChallenge(UUID takeoverChallenge) {
            this.takeoverChallenge = JsonField.ofNullable(takeoverChallenge);
            return this;
        }

        /**
         * The {@code trino_ref} property.
         *
         * @param trinoRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trinoRef(String trinoRef) {
            this.trinoRef = JsonField.ofNullable(trinoRef);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code PatchAirflowConnectionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchAirflowConnectionRequest build() {
            return new PatchAirflowConnectionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchAirflowConnectionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchAirflowConnectionRequest fromJson(String json) {
        return Utils.parse(json, PatchAirflowConnectionRequest.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
