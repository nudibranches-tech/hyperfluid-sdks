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
 * A bucket's lifecycle rules, the platform's own abort rule hidden.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketLifecycleResponse {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("pending")
    private Boolean pending;

    @JsonProperty("platform_abort_incomplete_multipart_days")
    private Integer platformAbortIncompleteMultipartDays;

    @JsonProperty("rules")
    private List<LifecycleRuleInput> rules;

    @JsonProperty("transition_classes")
    private List<String> transitionClasses;

    @JsonProperty("transition_minimum_object_size")
    private String transitionMinimumObjectSize;

    @JsonProperty("unavailable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketLifecycleResponse() {}

    private BucketLifecycleResponse(Builder builder) {
        this.available = builder.available;
        this.pending = builder.pending;
        this.platformAbortIncompleteMultipartDays = builder.platformAbortIncompleteMultipartDays;
        this.rules = Utils.copyList(builder.rules);
        this.transitionClasses = Utils.copyList(builder.transitionClasses);
        this.transitionMinimumObjectSize = builder.transitionMinimumObjectSize;
        this.unavailableReason = builder.unavailableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketLifecycleResponse}.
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
        builder.available = available;
        builder.pending = pending;
        builder.platformAbortIncompleteMultipartDays = platformAbortIncompleteMultipartDays;
        builder.rules = Utils.mutableList(rules);
        builder.transitionClasses = Utils.mutableList(transitionClasses);
        builder.transitionMinimumObjectSize = transitionMinimumObjectSize;
        builder.unavailableReason = unavailableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the rules can be changed on this bucket.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The backend does not hold <code>rules</code> yet: they are being applied, or the storage
     * refused them.
     *
     * @return the value, never null
     */
    public Boolean pending() {
        return Utils.required(pending, "pending");
    }

    /**
     * Hyperfluid aborts unfinished uploads after this many days on every bucket; a user rule cannot
     * ask for longer.
     *
     * @return the value, never null
     */
    public Integer platformAbortIncompleteMultipartDays() {
        return Utils.required(
                platformAbortIncompleteMultipartDays, "platform_abort_incomplete_multipart_days");
    }

    /**
     * The rules asked for, when Hyperfluid manages the bucket's lifecycle: held by the backend,
     * still being applied, or refused (<code>pending</code> says whether the backend holds them;
     * the bucket's <code>config_applied</code> tells a refusal). On a bucket whose rules were set
     * outside Hyperfluid, the rules the backend holds.
     *
     * @return the value, never null
     */
    public List<LifecycleRuleInput> rules() {
        return Utils.required(rules, "rules");
    }

    /**
     * The storage classes a transition may name on the bucket's zone. Empty: the zone offers no
     * transition.
     *
     * @return the value, never null
     */
    public List<String> transitionClasses() {
        return Utils.required(transitionClasses, "transition_classes");
    }

    /**
     * The minimum object size a transition applies to, fixed by the platform.
     *
     * @return the value, never null
     */
    public String transitionMinimumObjectSize() {
        return Utils.required(transitionMinimumObjectSize, "transition_minimum_object_size");
    }

    /**
     * The {@code unavailable_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BucketOptionUnavailable> unavailableReason() {
        return unavailableReason.asOptional();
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
        BucketLifecycleResponse that = (BucketLifecycleResponse) o;
        return Objects.equals(available, that.available)
                && Objects.equals(pending, that.pending)
                && Objects.equals(
                        platformAbortIncompleteMultipartDays,
                        that.platformAbortIncompleteMultipartDays)
                && Objects.equals(rules, that.rules)
                && Objects.equals(transitionClasses, that.transitionClasses)
                && Objects.equals(transitionMinimumObjectSize, that.transitionMinimumObjectSize)
                && Objects.equals(unavailableReason, that.unavailableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                pending,
                platformAbortIncompleteMultipartDays,
                rules,
                transitionClasses,
                transitionMinimumObjectSize,
                unavailableReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketLifecycleResponse{"
                + "available="
                + available
                + ", pending="
                + pending
                + ", platformAbortIncompleteMultipartDays="
                + platformAbortIncompleteMultipartDays
                + ", rules="
                + rules
                + ", transitionClasses="
                + transitionClasses
                + ", transitionMinimumObjectSize="
                + transitionMinimumObjectSize
                + ", unavailableReason="
                + unavailableReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketLifecycleResponse}. */
    public static final class Builder {
        private Boolean available;
        private Boolean pending;
        private Integer platformAbortIncompleteMultipartDays;
        private List<LifecycleRuleInput> rules;
        private List<String> transitionClasses;
        private String transitionMinimumObjectSize;
        private JsonField<BucketOptionUnavailable> unavailableReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the rules can be changed on this bucket.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The backend does not hold <code>rules</code> yet: they are being applied, or the storage
         * refused them.
         *
         * @param pending the value
         * @return this builder
         */
        public Builder pending(Boolean pending) {
            this.pending = pending;
            return this;
        }

        /**
         * Hyperfluid aborts unfinished uploads after this many days on every bucket; a user rule
         * cannot ask for longer.
         *
         * @param platformAbortIncompleteMultipartDays the value
         * @return this builder
         */
        public Builder platformAbortIncompleteMultipartDays(
                Integer platformAbortIncompleteMultipartDays) {
            this.platformAbortIncompleteMultipartDays = platformAbortIncompleteMultipartDays;
            return this;
        }

        /**
         * The rules asked for, when Hyperfluid manages the bucket's lifecycle: held by the backend,
         * still being applied, or refused (<code>pending</code> says whether the backend holds
         * them; the bucket's <code>config_applied</code> tells a refusal). On a bucket whose rules
         * were set outside Hyperfluid, the rules the backend holds.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<LifecycleRuleInput> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(LifecycleRuleInput item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
            return this;
        }

        /**
         * The storage classes a transition may name on the bucket's zone. Empty: the zone offers no
         * transition.
         *
         * @param transitionClasses the value
         * @return this builder
         */
        public Builder transitionClasses(List<String> transitionClasses) {
            this.transitionClasses = Utils.mutableList(transitionClasses);
            return this;
        }

        /**
         * Adds an item to {@code transition_classes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTransitionClassesItem(String item) {
            if (this.transitionClasses == null) {
                this.transitionClasses = new ArrayList<>();
            }
            this.transitionClasses.add(item);
            return this;
        }

        /**
         * The minimum object size a transition applies to, fixed by the platform.
         *
         * @param transitionMinimumObjectSize the value
         * @return this builder
         */
        public Builder transitionMinimumObjectSize(String transitionMinimumObjectSize) {
            this.transitionMinimumObjectSize = transitionMinimumObjectSize;
            return this;
        }

        /**
         * The {@code unavailable_reason} property.
         *
         * @param unavailableReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unavailableReason(BucketOptionUnavailable unavailableReason) {
            this.unavailableReason = JsonField.ofNullable(unavailableReason);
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
         * The {@code BucketLifecycleResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketLifecycleResponse build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(pending, "pending");
            Utils.checkRequired(
                    platformAbortIncompleteMultipartDays,
                    "platform_abort_incomplete_multipart_days");
            Utils.checkRequired(rules, "rules");
            Utils.checkRequired(transitionClasses, "transition_classes");
            Utils.checkRequired(transitionMinimumObjectSize, "transition_minimum_object_size");
            return new BucketLifecycleResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketLifecycleResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketLifecycleResponse fromJson(String json) {
        return Utils.parse(json, BucketLifecycleResponse.class);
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
