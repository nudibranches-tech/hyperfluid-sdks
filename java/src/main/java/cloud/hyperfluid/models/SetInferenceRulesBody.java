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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The rules to change; an absent field is left as it is. Written in dependency order, each change
 * recorded in the organization's audit log.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetInferenceRulesBody {
    @JsonProperty("client_tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> clientTags = JsonField.missing();

    @JsonProperty("overflow_external")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> overflowExternal = JsonField.missing();

    @JsonProperty("overflow_federation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> overflowFederation = JsonField.missing();

    @JsonProperty("required_certifications")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> requiredCertifications = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetInferenceRulesBody() {}

    private SetInferenceRulesBody(Builder builder) {
        this.clientTags = builder.clientTags;
        this.overflowExternal = builder.overflowExternal;
        this.overflowFederation = builder.overflowFederation;
        this.requiredCertifications = builder.requiredCertifications.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetInferenceRulesBody}.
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
        builder.clientTags = clientTags;
        builder.overflowExternal = overflowExternal;
        builder.overflowFederation = overflowFederation;
        builder.requiredCertifications = requiredCertifications.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code client_tags} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> clientTags() {
        return clientTags.asOptional();
    }

    /**
     * Can be turned on only while overflow to the federation is on after the save.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> overflowExternal() {
        return overflowExternal.asOptional();
    }

    /**
     * The {@code overflow_federation} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> overflowFederation() {
        return overflowFederation.asOptional();
    }

    /**
     * The whole list. New names come from the platform vocabulary; the platform's own
     * certifications stay.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> requiredCertifications() {
        return requiredCertifications.asOptional();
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
        SetInferenceRulesBody that = (SetInferenceRulesBody) o;
        return Objects.equals(clientTags, that.clientTags)
                && Objects.equals(overflowExternal, that.overflowExternal)
                && Objects.equals(overflowFederation, that.overflowFederation)
                && Objects.equals(requiredCertifications, that.requiredCertifications)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientTags,
                overflowExternal,
                overflowFederation,
                requiredCertifications,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SetInferenceRulesBody{"
                + "clientTags="
                + clientTags
                + ", overflowExternal="
                + overflowExternal
                + ", overflowFederation="
                + overflowFederation
                + ", requiredCertifications="
                + requiredCertifications
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetInferenceRulesBody}. */
    public static final class Builder {
        private JsonField<Boolean> clientTags = JsonField.missing();
        private JsonField<Boolean> overflowExternal = JsonField.missing();
        private JsonField<Boolean> overflowFederation = JsonField.missing();
        private JsonField<List<String>> requiredCertifications = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code client_tags} property.
         *
         * @param clientTags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientTags(Boolean clientTags) {
            this.clientTags = JsonField.ofNullable(clientTags);
            return this;
        }

        /**
         * Can be turned on only while overflow to the federation is on after the save.
         *
         * @param overflowExternal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder overflowExternal(Boolean overflowExternal) {
            this.overflowExternal = JsonField.ofNullable(overflowExternal);
            return this;
        }

        /**
         * The {@code overflow_federation} property.
         *
         * @param overflowFederation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder overflowFederation(Boolean overflowFederation) {
            this.overflowFederation = JsonField.ofNullable(overflowFederation);
            return this;
        }

        /**
         * The whole list. New names come from the platform vocabulary; the platform's own
         * certifications stay.
         *
         * @param requiredCertifications the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requiredCertifications(List<String> requiredCertifications) {
            this.requiredCertifications =
                    JsonField.ofNullable(Utils.mutableList(requiredCertifications));
            return this;
        }

        /**
         * Adds an item to {@code required_certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequiredCertificationsItem(String item) {
            List<String> items = this.requiredCertifications.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.requiredCertifications = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code SetInferenceRulesBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetInferenceRulesBody build() {
            return new SetInferenceRulesBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetInferenceRulesBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetInferenceRulesBody fromJson(String json) {
        return Utils.parse(json, SetInferenceRulesBody.class);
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
