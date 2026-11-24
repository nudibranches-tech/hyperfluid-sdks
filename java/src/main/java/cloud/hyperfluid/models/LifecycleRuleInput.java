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
 * One lifecycle rule. Without an <code>id</code>, the console gives it one that depends only on the
 * rule.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LifecycleRuleInput {
    @JsonProperty("abort_incomplete_multipart_upload")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AbortIncompleteMultipartUploadInput> abortIncompleteMultipartUpload =
            JsonField.missing();

    @JsonProperty("expiration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LifecycleExpirationInput> expiration = JsonField.missing();

    @JsonProperty("filter")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LifecycleFilterInput> filter = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("noncurrent_version_expiration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NoncurrentVersionExpirationInput> noncurrentVersionExpiration =
            JsonField.missing();

    @JsonProperty("noncurrent_version_transitions")
    private List<NoncurrentVersionTransitionInput> noncurrentVersionTransitions;

    @JsonProperty("status")
    private LifecycleRuleStatusInput status;

    @JsonProperty("transitions")
    private List<LifecycleTransitionInput> transitions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LifecycleRuleInput() {}

    private LifecycleRuleInput(Builder builder) {
        this.abortIncompleteMultipartUpload = builder.abortIncompleteMultipartUpload;
        this.expiration = builder.expiration;
        this.filter = builder.filter;
        this.id = builder.id;
        this.noncurrentVersionExpiration = builder.noncurrentVersionExpiration;
        this.noncurrentVersionTransitions = Utils.copyList(builder.noncurrentVersionTransitions);
        this.status = builder.status;
        this.transitions = Utils.copyList(builder.transitions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LifecycleRuleInput}.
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
        builder.abortIncompleteMultipartUpload = abortIncompleteMultipartUpload;
        builder.expiration = expiration;
        builder.filter = filter;
        builder.id = id;
        builder.noncurrentVersionExpiration = noncurrentVersionExpiration;
        builder.noncurrentVersionTransitions = Utils.mutableList(noncurrentVersionTransitions);
        builder.status = status;
        builder.transitions = Utils.mutableList(transitions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code abort_incomplete_multipart_upload} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AbortIncompleteMultipartUploadInput> abortIncompleteMultipartUpload() {
        return abortIncompleteMultipartUpload.asOptional();
    }

    /**
     * The {@code expiration} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LifecycleExpirationInput> expiration() {
        return expiration.asOptional();
    }

    /**
     * The {@code filter} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LifecycleFilterInput> filter() {
        return filter.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * The {@code noncurrent_version_expiration} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NoncurrentVersionExpirationInput> noncurrentVersionExpiration() {
        return noncurrentVersionExpiration.asOptional();
    }

    /**
     * The {@code noncurrent_version_transitions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<NoncurrentVersionTransitionInput>> noncurrentVersionTransitions() {
        return Optional.ofNullable(noncurrentVersionTransitions);
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public LifecycleRuleStatusInput status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code transitions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<LifecycleTransitionInput>> transitions() {
        return Optional.ofNullable(transitions);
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
        LifecycleRuleInput that = (LifecycleRuleInput) o;
        return Objects.equals(abortIncompleteMultipartUpload, that.abortIncompleteMultipartUpload)
                && Objects.equals(expiration, that.expiration)
                && Objects.equals(filter, that.filter)
                && Objects.equals(id, that.id)
                && Objects.equals(noncurrentVersionExpiration, that.noncurrentVersionExpiration)
                && Objects.equals(noncurrentVersionTransitions, that.noncurrentVersionTransitions)
                && Objects.equals(status, that.status)
                && Objects.equals(transitions, that.transitions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                abortIncompleteMultipartUpload,
                expiration,
                filter,
                id,
                noncurrentVersionExpiration,
                noncurrentVersionTransitions,
                status,
                transitions,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LifecycleRuleInput{"
                + "abortIncompleteMultipartUpload="
                + abortIncompleteMultipartUpload
                + ", expiration="
                + expiration
                + ", filter="
                + filter
                + ", id="
                + id
                + ", noncurrentVersionExpiration="
                + noncurrentVersionExpiration
                + ", noncurrentVersionTransitions="
                + noncurrentVersionTransitions
                + ", status="
                + status
                + ", transitions="
                + transitions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LifecycleRuleInput}. */
    public static final class Builder {
        private JsonField<AbortIncompleteMultipartUploadInput> abortIncompleteMultipartUpload =
                JsonField.missing();
        private JsonField<LifecycleExpirationInput> expiration = JsonField.missing();
        private JsonField<LifecycleFilterInput> filter = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private JsonField<NoncurrentVersionExpirationInput> noncurrentVersionExpiration =
                JsonField.missing();
        private List<NoncurrentVersionTransitionInput> noncurrentVersionTransitions;
        private LifecycleRuleStatusInput status;
        private List<LifecycleTransitionInput> transitions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code abort_incomplete_multipart_upload} property.
         *
         * @param abortIncompleteMultipartUpload the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder abortIncompleteMultipartUpload(
                AbortIncompleteMultipartUploadInput abortIncompleteMultipartUpload) {
            this.abortIncompleteMultipartUpload =
                    JsonField.ofNullable(abortIncompleteMultipartUpload);
            return this;
        }

        /**
         * The {@code expiration} property.
         *
         * @param expiration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiration(LifecycleExpirationInput expiration) {
            this.expiration = JsonField.ofNullable(expiration);
            return this;
        }

        /**
         * The {@code filter} property.
         *
         * @param filter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filter(LifecycleFilterInput filter) {
            this.filter = JsonField.ofNullable(filter);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code noncurrent_version_expiration} property.
         *
         * @param noncurrentVersionExpiration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder noncurrentVersionExpiration(
                NoncurrentVersionExpirationInput noncurrentVersionExpiration) {
            this.noncurrentVersionExpiration = JsonField.ofNullable(noncurrentVersionExpiration);
            return this;
        }

        /**
         * The {@code noncurrent_version_transitions} property.
         *
         * @param noncurrentVersionTransitions the value
         * @return this builder
         */
        public Builder noncurrentVersionTransitions(
                List<NoncurrentVersionTransitionInput> noncurrentVersionTransitions) {
            this.noncurrentVersionTransitions = Utils.mutableList(noncurrentVersionTransitions);
            return this;
        }

        /**
         * Adds an item to {@code noncurrent_version_transitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNoncurrentVersionTransitionsItem(NoncurrentVersionTransitionInput item) {
            if (this.noncurrentVersionTransitions == null) {
                this.noncurrentVersionTransitions = new ArrayList<>();
            }
            this.noncurrentVersionTransitions.add(item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(LifecycleRuleStatusInput status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code transitions} property.
         *
         * @param transitions the value
         * @return this builder
         */
        public Builder transitions(List<LifecycleTransitionInput> transitions) {
            this.transitions = Utils.mutableList(transitions);
            return this;
        }

        /**
         * Adds an item to {@code transitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTransitionsItem(LifecycleTransitionInput item) {
            if (this.transitions == null) {
                this.transitions = new ArrayList<>();
            }
            this.transitions.add(item);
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
         * The {@code LifecycleRuleInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LifecycleRuleInput build() {
            Utils.checkRequired(status, "status");
            return new LifecycleRuleInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code LifecycleRuleInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LifecycleRuleInput fromJson(String json) {
        return Utils.parse(json, LifecycleRuleInput.class);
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
