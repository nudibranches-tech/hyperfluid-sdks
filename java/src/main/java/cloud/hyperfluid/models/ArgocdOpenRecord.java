// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * A pause or a revision override Hyperfluid still holds open.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdOpenRecord {
    @JsonProperty("argo_instance")
    private String argoInstance;

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by_name")
    private String byName;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("kind")
    private ArgocdOpenRecordKind kind;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdOpenRecord() {}

    private ArgocdOpenRecord(Builder builder) {
        this.argoInstance = builder.argoInstance;
        this.at = builder.at;
        this.byName = builder.byName;
        this.harborId = builder.harborId;
        this.kind = builder.kind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdOpenRecord}.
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
        builder.argoInstance = argoInstance;
        builder.at = at;
        builder.byName = byName;
        builder.harborId = harborId;
        builder.kind = kind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code argo_instance} property.
     *
     * @return the value, never null
     */
    public String argoInstance() {
        return Utils.required(argoInstance, "argo_instance");
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code by_name} property.
     *
     * @return the value, never null
     */
    public String byName() {
        return Utils.required(byName, "by_name");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ArgocdOpenRecordKind kind() {
        return Utils.required(kind, "kind");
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
        ArgocdOpenRecord that = (ArgocdOpenRecord) o;
        return Objects.equals(argoInstance, that.argoInstance)
                && Objects.equals(at, that.at)
                && Objects.equals(byName, that.byName)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(argoInstance, at, byName, harborId, kind, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdOpenRecord{"
                + "argoInstance="
                + argoInstance
                + ", at="
                + at
                + ", byName="
                + byName
                + ", harborId="
                + harborId
                + ", kind="
                + kind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdOpenRecord}. */
    public static final class Builder {
        private String argoInstance;
        private OffsetDateTime at;
        private String byName;
        private UUID harborId;
        private ArgocdOpenRecordKind kind;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code argo_instance} property.
         *
         * @param argoInstance the value
         * @return this builder
         */
        public Builder argoInstance(String argoInstance) {
            this.argoInstance = argoInstance;
            return this;
        }

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code by_name} property.
         *
         * @param byName the value
         * @return this builder
         */
        public Builder byName(String byName) {
            this.byName = byName;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ArgocdOpenRecordKind kind) {
            this.kind = kind;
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
         * The {@code ArgocdOpenRecord}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdOpenRecord build() {
            Utils.checkRequired(argoInstance, "argo_instance");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(byName, "by_name");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(kind, "kind");
            return new ArgocdOpenRecord(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdOpenRecord}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdOpenRecord fromJson(String json) {
        return Utils.parse(json, ArgocdOpenRecord.class);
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
