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
 * An environment was labelled, or its discoverability changed (ADR-0077 cycle 2, B22). The label is
 * organizational metadata, never a guess.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EnvironmentClassifiedLog {
    @JsonProperty("changed_by")
    private String changedBy;

    @JsonProperty("classification")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> classification = JsonField.missing();

    @JsonProperty("discoverable")
    private Boolean discoverable;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("previous_classification")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> previousClassification = JsonField.missing();

    @JsonProperty("previous_discoverable")
    private Boolean previousDiscoverable;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnvironmentClassifiedLog() {}

    private EnvironmentClassifiedLog(Builder builder) {
        this.changedBy = builder.changedBy;
        this.classification = builder.classification;
        this.discoverable = builder.discoverable;
        this.harborId = builder.harborId;
        this.organizationId = builder.organizationId;
        this.previousClassification = builder.previousClassification;
        this.previousDiscoverable = builder.previousDiscoverable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnvironmentClassifiedLog}.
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
        builder.changedBy = changedBy;
        builder.classification = classification;
        builder.discoverable = discoverable;
        builder.harborId = harborId;
        builder.organizationId = organizationId;
        builder.previousClassification = previousClassification;
        builder.previousDiscoverable = previousDiscoverable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code> of whoever made the
     * change.
     *
     * @return the value, never null
     */
    public String changedBy() {
        return Utils.required(changedBy, "changed_by");
    }

    /**
     * The label after, absent when it was cleared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> classification() {
        return classification.asOptional();
    }

    /**
     * The {@code discoverable} property.
     *
     * @return the value, never null
     */
    public Boolean discoverable() {
        return Utils.required(discoverable, "discoverable");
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The label before (<code>production</code>, <code>staging</code>, <code>development</code>,
     * <code>regulated</code>), absent when the environment was unlabelled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> previousClassification() {
        return previousClassification.asOptional();
    }

    /**
     * The {@code previous_discoverable} property.
     *
     * @return the value, never null
     */
    public Boolean previousDiscoverable() {
        return Utils.required(previousDiscoverable, "previous_discoverable");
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
        EnvironmentClassifiedLog that = (EnvironmentClassifiedLog) o;
        return Objects.equals(changedBy, that.changedBy)
                && Objects.equals(classification, that.classification)
                && Objects.equals(discoverable, that.discoverable)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(previousClassification, that.previousClassification)
                && Objects.equals(previousDiscoverable, that.previousDiscoverable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                changedBy,
                classification,
                discoverable,
                harborId,
                organizationId,
                previousClassification,
                previousDiscoverable,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EnvironmentClassifiedLog{"
                + "changedBy="
                + changedBy
                + ", classification="
                + classification
                + ", discoverable="
                + discoverable
                + ", harborId="
                + harborId
                + ", organizationId="
                + organizationId
                + ", previousClassification="
                + previousClassification
                + ", previousDiscoverable="
                + previousDiscoverable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnvironmentClassifiedLog}. */
    public static final class Builder {
        private String changedBy;
        private JsonField<String> classification = JsonField.missing();
        private Boolean discoverable;
        private UUID harborId;
        private UUID organizationId;
        private JsonField<String> previousClassification = JsonField.missing();
        private Boolean previousDiscoverable;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>user:&lt;id&gt;</code> or <code>service_account:&lt;id&gt;</code> of whoever made
         * the change.
         *
         * @param changedBy the value
         * @return this builder
         */
        public Builder changedBy(String changedBy) {
            this.changedBy = changedBy;
            return this;
        }

        /**
         * The label after, absent when it was cleared.
         *
         * @param classification the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder classification(String classification) {
            this.classification = JsonField.ofNullable(classification);
            return this;
        }

        /**
         * The {@code discoverable} property.
         *
         * @param discoverable the value
         * @return this builder
         */
        public Builder discoverable(Boolean discoverable) {
            this.discoverable = discoverable;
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
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The label before (<code>production</code>, <code>staging</code>, <code>development</code>
         * , <code>regulated</code>), absent when the environment was unlabelled.
         *
         * @param previousClassification the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previousClassification(String previousClassification) {
            this.previousClassification = JsonField.ofNullable(previousClassification);
            return this;
        }

        /**
         * The {@code previous_discoverable} property.
         *
         * @param previousDiscoverable the value
         * @return this builder
         */
        public Builder previousDiscoverable(Boolean previousDiscoverable) {
            this.previousDiscoverable = previousDiscoverable;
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
         * The {@code EnvironmentClassifiedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnvironmentClassifiedLog build() {
            Utils.checkRequired(changedBy, "changed_by");
            Utils.checkRequired(discoverable, "discoverable");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(previousDiscoverable, "previous_discoverable");
            return new EnvironmentClassifiedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnvironmentClassifiedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnvironmentClassifiedLog fromJson(String json) {
        return Utils.parse(json, EnvironmentClassifiedLog.class);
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
