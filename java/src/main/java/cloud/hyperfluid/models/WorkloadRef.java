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

/**
 * A <code>(namespace, kind, name)</code> identity for cross-referencing a workload without
 * repeating its whole row.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkloadRef {
    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("harbor_slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> harborSlug = JsonField.missing();

    @JsonProperty("kind")
    private WorkloadKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadRef() {}

    private WorkloadRef(Builder builder) {
        this.harborId = builder.harborId;
        this.harborSlug = builder.harborSlug;
        this.kind = builder.kind;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.organizationId = builder.organizationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadRef}.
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
        builder.harborId = harborId;
        builder.harborSlug = harborSlug;
        builder.kind = kind;
        builder.name = name;
        builder.namespace = namespace;
        builder.organizationId = organizationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code harbor_slug} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> harborSlug() {
        return harborSlug.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public WorkloadKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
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
        WorkloadRef that = (WorkloadRef) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                harborId, harborSlug, kind, name, namespace, organizationId, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadRef{"
                + "harborId="
                + harborId
                + ", harborSlug="
                + harborSlug
                + ", kind="
                + kind
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", organizationId="
                + organizationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadRef}. */
    public static final class Builder {
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<String> harborSlug = JsonField.missing();
        private WorkloadKind kind;
        private String name;
        private String namespace;
        private JsonField<UUID> organizationId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = JsonField.ofNullable(harborSlug);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(WorkloadKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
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
         * The {@code WorkloadRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadRef build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            return new WorkloadRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadRef fromJson(String json) {
        return Utils.parse(json, WorkloadRef.class);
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
