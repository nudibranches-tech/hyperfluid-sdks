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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HfBucketView {
    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdAt = JsonField.missing();

    @JsonProperty("harbor_name")
    private String harborName;

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceOrigin> source = JsonField.missing();

    @JsonProperty("status_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> statusMessage = JsonField.missing();

    @JsonProperty("zone_id")
    private String zoneId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HfBucketView() {}

    private HfBucketView(Builder builder) {
        this.createdAt = builder.createdAt;
        this.harborName = builder.harborName;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.ready = builder.ready;
        this.source = builder.source;
        this.statusMessage = builder.statusMessage;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HfBucketView}.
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
        builder.createdAt = createdAt;
        builder.harborName = harborName;
        builder.name = name;
        builder.namespace = namespace;
        builder.ready = ready;
        builder.source = source;
        builder.statusMessage = statusMessage;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * RFC 3339 timestamp of when the HFBucket CR was created in the cluster.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdAt() {
        return createdAt.asOptional();
    }

    /**
     * The {@code harbor_name} property.
     *
     * @return the value, never null
     */
    public String harborName() {
        return Utils.required(harborName, "harbor_name");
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
     * True when the operator has marked the bucket as Ready in <code>.status</code>.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceOrigin> source() {
        return source.asOptional();
    }

    /**
     * The {@code status_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> statusMessage() {
        return statusMessage.asOptional();
    }

    /**
     * Storage zone the bucket lives in (<code>"default"</code> for the primary).
     *
     * @return the value, never null
     */
    public String zoneId() {
        return Utils.required(zoneId, "zone_id");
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
        HfBucketView that = (HfBucketView) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(harborName, that.harborName)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(ready, that.ready)
                && Objects.equals(source, that.source)
                && Objects.equals(statusMessage, that.statusMessage)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                harborName,
                name,
                namespace,
                ready,
                source,
                statusMessage,
                zoneId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HfBucketView{"
                + "createdAt="
                + createdAt
                + ", harborName="
                + harborName
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", ready="
                + ready
                + ", source="
                + source
                + ", statusMessage="
                + statusMessage
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HfBucketView}. */
    public static final class Builder {
        private JsonField<String> createdAt = JsonField.missing();
        private String harborName;
        private String name;
        private String namespace;
        private Boolean ready;
        private JsonField<ResourceOrigin> source = JsonField.missing();
        private JsonField<String> statusMessage = JsonField.missing();
        private String zoneId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * RFC 3339 timestamp of when the HFBucket CR was created in the cluster.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
            return this;
        }

        /**
         * The {@code harbor_name} property.
         *
         * @param harborName the value
         * @return this builder
         */
        public Builder harborName(String harborName) {
            this.harborName = harborName;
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
         * True when the operator has marked the bucket as Ready in <code>.status</code>.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(ResourceOrigin source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * The {@code status_message} property.
         *
         * @param statusMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder statusMessage(String statusMessage) {
            this.statusMessage = JsonField.ofNullable(statusMessage);
            return this;
        }

        /**
         * Storage zone the bucket lives in (<code>"default"</code> for the primary).
         *
         * @param zoneId the value
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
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
         * The {@code HfBucketView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfBucketView build() {
            Utils.checkRequired(harborName, "harbor_name");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(zoneId, "zone_id");
            return new HfBucketView(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfBucketView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfBucketView fromJson(String json) {
        return Utils.parse(json, HfBucketView.class);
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
