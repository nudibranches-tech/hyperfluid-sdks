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
public final class IssueS3KeyRequest {
    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("rotate")
    private Boolean rotate;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    @JsonProperty("zone_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> zoneId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssueS3KeyRequest() {}

    private IssueS3KeyRequest(Builder builder) {
        this.label = builder.label;
        this.rotate = builder.rotate;
        this.serviceAccountId = builder.serviceAccountId;
        this.zoneId = builder.zoneId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssueS3KeyRequest}.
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
        builder.label = label;
        builder.rotate = rotate;
        builder.serviceAccountId = serviceAccountId;
        builder.zoneId = zoneId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code label} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * Without this a re-issue returns the same credential: a derived key is a pure function of
     * <code>(ring, tenant, subject, epoch)</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> rotate() {
        return Optional.ofNullable(rotate);
    }

    /**
     * The {@code service_account_id} property.
     *
     * @return the value, never null
     */
    public UUID serviceAccountId() {
        return Utils.required(serviceAccountId, "service_account_id");
    }

    /**
     * The {@code zone_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> zoneId() {
        return zoneId.asOptional();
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
        IssueS3KeyRequest that = (IssueS3KeyRequest) o;
        return Objects.equals(label, that.label)
                && Objects.equals(rotate, that.rotate)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(zoneId, that.zoneId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label, rotate, serviceAccountId, zoneId, additionalProperties);
    }

    @Override
    public String toString() {
        return "IssueS3KeyRequest{"
                + "label="
                + label
                + ", rotate="
                + rotate
                + ", serviceAccountId="
                + serviceAccountId
                + ", zoneId="
                + zoneId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssueS3KeyRequest}. */
    public static final class Builder {
        private JsonField<String> label = JsonField.missing();
        private Boolean rotate;
        private UUID serviceAccountId;
        private JsonField<String> zoneId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code label} property.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * Without this a re-issue returns the same credential: a derived key is a pure function of
         * <code>(ring, tenant, subject, epoch)</code>.
         *
         * @param rotate the value
         * @return this builder
         */
        public Builder rotate(Boolean rotate) {
            this.rotate = rotate;
            return this;
        }

        /**
         * The {@code service_account_id} property.
         *
         * @param serviceAccountId the value
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
            return this;
        }

        /**
         * The {@code zone_id} property.
         *
         * @param zoneId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = JsonField.ofNullable(zoneId);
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
         * The {@code IssueS3KeyRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssueS3KeyRequest build() {
            Utils.checkRequired(serviceAccountId, "service_account_id");
            return new IssueS3KeyRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssueS3KeyRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IssueS3KeyRequest fromJson(String json) {
        return Utils.parse(json, IssueS3KeyRequest.class);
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
