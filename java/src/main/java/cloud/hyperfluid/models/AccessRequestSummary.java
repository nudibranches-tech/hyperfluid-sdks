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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the top-bar button of a member shows. Counts only: nothing here names a requester, a reason
 * or an approver.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestSummary {
    @JsonProperty("ending_soon")
    private List<EndingAccessRef> endingSoon;

    @JsonProperty("mine_open")
    private Integer mineOpen;

    @JsonProperty("mine_updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> mineUpdatedAt = JsonField.missing();

    @JsonProperty("to_review")
    private Integer toReview;

    @JsonProperty("to_review_closing_soon")
    private Integer toReviewClosingSoon;

    @JsonProperty("to_review_hidden_need_owner")
    private Integer toReviewHiddenNeedOwner;

    @JsonProperty("to_review_sensitive")
    private Integer toReviewSensitive;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestSummary() {}

    private AccessRequestSummary(Builder builder) {
        this.endingSoon = Utils.copyList(builder.endingSoon);
        this.mineOpen = builder.mineOpen;
        this.mineUpdatedAt = builder.mineUpdatedAt;
        this.toReview = builder.toReview;
        this.toReviewClosingSoon = builder.toReviewClosingSoon;
        this.toReviewHiddenNeedOwner = builder.toReviewHiddenNeedOwner;
        this.toReviewSensitive = builder.toReviewSensitive;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestSummary}.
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
        builder.endingSoon = Utils.mutableList(endingSoon);
        builder.mineOpen = mineOpen;
        builder.mineUpdatedAt = mineUpdatedAt;
        builder.toReview = toReview;
        builder.toReviewClosingSoon = toReviewClosingSoon;
        builder.toReviewHiddenNeedOwner = toReviewHiddenNeedOwner;
        builder.toReviewSensitive = toReviewSensitive;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Access written by the caller's requests that ends within 7 days, soonest first.
     *
     * @return the value, never null
     */
    public List<EndingAccessRef> endingSoon() {
        return Utils.required(endingSoon, "ending_soon");
    }

    /**
     * Requests the caller opened that are not finished.
     *
     * @return the value, never null
     */
    public Integer mineOpen() {
        return Utils.required(mineOpen, "mine_open");
    }

    /**
     * When any request the caller opened last changed: the console compares it with the last time
     * they looked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> mineUpdatedAt() {
        return mineUpdatedAt.asOptional();
    }

    /**
     * Open requests of other members the caller could decide.
     *
     * @return the value, never null
     */
    public Integer toReview() {
        return Utils.required(toReview, "to_review");
    }

    /**
     * Of those, the ones that expire within 48 hours.
     *
     * @return the value, never null
     */
    public Integer toReviewClosingSoon() {
        return Utils.required(toReviewClosingSoon, "to_review_closing_soon");
    }

    /**
     * Open requests on a scope the caller can grant on (<code>grant:create</code> covering it) that
     * they are not eligible to decide, so someone with more access has to. Zero for a caller who
     * cannot grant there; never names that someone.
     *
     * @return the value, never null
     */
    public Integer toReviewHiddenNeedOwner() {
        return Utils.required(toReviewHiddenNeedOwner, "to_review_hidden_need_owner");
    }

    /**
     * Of those, the ones under the stricter rule of sensitive access.
     *
     * @return the value, never null
     */
    public Integer toReviewSensitive() {
        return Utils.required(toReviewSensitive, "to_review_sensitive");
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
        AccessRequestSummary that = (AccessRequestSummary) o;
        return Objects.equals(endingSoon, that.endingSoon)
                && Objects.equals(mineOpen, that.mineOpen)
                && Objects.equals(mineUpdatedAt, that.mineUpdatedAt)
                && Objects.equals(toReview, that.toReview)
                && Objects.equals(toReviewClosingSoon, that.toReviewClosingSoon)
                && Objects.equals(toReviewHiddenNeedOwner, that.toReviewHiddenNeedOwner)
                && Objects.equals(toReviewSensitive, that.toReviewSensitive)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                endingSoon,
                mineOpen,
                mineUpdatedAt,
                toReview,
                toReviewClosingSoon,
                toReviewHiddenNeedOwner,
                toReviewSensitive,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestSummary{"
                + "endingSoon="
                + endingSoon
                + ", mineOpen="
                + mineOpen
                + ", mineUpdatedAt="
                + mineUpdatedAt
                + ", toReview="
                + toReview
                + ", toReviewClosingSoon="
                + toReviewClosingSoon
                + ", toReviewHiddenNeedOwner="
                + toReviewHiddenNeedOwner
                + ", toReviewSensitive="
                + toReviewSensitive
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestSummary}. */
    public static final class Builder {
        private List<EndingAccessRef> endingSoon;
        private Integer mineOpen;
        private JsonField<OffsetDateTime> mineUpdatedAt = JsonField.missing();
        private Integer toReview;
        private Integer toReviewClosingSoon;
        private Integer toReviewHiddenNeedOwner;
        private Integer toReviewSensitive;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Access written by the caller's requests that ends within 7 days, soonest first.
         *
         * @param endingSoon the value
         * @return this builder
         */
        public Builder endingSoon(List<EndingAccessRef> endingSoon) {
            this.endingSoon = Utils.mutableList(endingSoon);
            return this;
        }

        /**
         * Adds an item to {@code ending_soon}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEndingSoonItem(EndingAccessRef item) {
            if (this.endingSoon == null) {
                this.endingSoon = new ArrayList<>();
            }
            this.endingSoon.add(item);
            return this;
        }

        /**
         * Requests the caller opened that are not finished.
         *
         * @param mineOpen the value
         * @return this builder
         */
        public Builder mineOpen(Integer mineOpen) {
            this.mineOpen = mineOpen;
            return this;
        }

        /**
         * When any request the caller opened last changed: the console compares it with the last
         * time they looked.
         *
         * @param mineUpdatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mineUpdatedAt(OffsetDateTime mineUpdatedAt) {
            this.mineUpdatedAt = JsonField.ofNullable(mineUpdatedAt);
            return this;
        }

        /**
         * Open requests of other members the caller could decide.
         *
         * @param toReview the value
         * @return this builder
         */
        public Builder toReview(Integer toReview) {
            this.toReview = toReview;
            return this;
        }

        /**
         * Of those, the ones that expire within 48 hours.
         *
         * @param toReviewClosingSoon the value
         * @return this builder
         */
        public Builder toReviewClosingSoon(Integer toReviewClosingSoon) {
            this.toReviewClosingSoon = toReviewClosingSoon;
            return this;
        }

        /**
         * Open requests on a scope the caller can grant on (<code>grant:create</code> covering it)
         * that they are not eligible to decide, so someone with more access has to. Zero for a
         * caller who cannot grant there; never names that someone.
         *
         * @param toReviewHiddenNeedOwner the value
         * @return this builder
         */
        public Builder toReviewHiddenNeedOwner(Integer toReviewHiddenNeedOwner) {
            this.toReviewHiddenNeedOwner = toReviewHiddenNeedOwner;
            return this;
        }

        /**
         * Of those, the ones under the stricter rule of sensitive access.
         *
         * @param toReviewSensitive the value
         * @return this builder
         */
        public Builder toReviewSensitive(Integer toReviewSensitive) {
            this.toReviewSensitive = toReviewSensitive;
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
         * The {@code AccessRequestSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestSummary build() {
            Utils.checkRequired(endingSoon, "ending_soon");
            Utils.checkRequired(mineOpen, "mine_open");
            Utils.checkRequired(toReview, "to_review");
            Utils.checkRequired(toReviewClosingSoon, "to_review_closing_soon");
            Utils.checkRequired(toReviewHiddenNeedOwner, "to_review_hidden_need_owner");
            Utils.checkRequired(toReviewSensitive, "to_review_sensitive");
            return new AccessRequestSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestSummary fromJson(String json) {
        return Utils.parse(json, AccessRequestSummary.class);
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
