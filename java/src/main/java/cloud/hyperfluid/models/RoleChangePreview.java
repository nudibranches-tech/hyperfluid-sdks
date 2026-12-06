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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What an edit of a role's permission bundle would do (ADR-0077 cycle 2, D-C2-15).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RoleChangePreview {
    @JsonProperty("becomes_sensitive")
    private Boolean becomesSensitive;

    @JsonProperty("holders")
    private RoleHolders holders;

    @JsonProperty("lose_elsewhere_held")
    private Integer loseElsewhereHeld;

    @JsonProperty("needs_request")
    private Boolean needsRequest;

    @JsonProperty("open_requests_reclassified")
    private Integer openRequestsReclassified;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RoleChangePreview() {}

    private RoleChangePreview(Builder builder) {
        this.becomesSensitive = builder.becomesSensitive;
        this.holders = builder.holders;
        this.loseElsewhereHeld = builder.loseElsewhereHeld;
        this.needsRequest = builder.needsRequest;
        this.openRequestsReclassified = builder.openRequestsReclassified;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RoleChangePreview}.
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
        builder.becomesSensitive = becomesSensitive;
        builder.holders = holders;
        builder.loseElsewhereHeld = loseElsewhereHeld;
        builder.needsRequest = needsRequest;
        builder.openRequestsReclassified = openRequestsReclassified;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The role holds no sensitive permission today and would after the edit.
     *
     * @return the value, never null
     */
    public Boolean becomesSensitive() {
        return Utils.required(becomesSensitive, "becomes_sensitive");
    }

    /**
     * The {@code holders} property.
     *
     * @return the value, never null
     */
    public RoleHolders holders() {
        return Utils.required(holders, "holders");
    }

    /**
     * Holders that keep a removed permission through another allow.
     *
     * @return the value, never null
     */
    public Integer loseElsewhereHeld() {
        return Utils.required(loseElsewhereHeld, "lose_elsewhere_held");
    }

    /**
     * Saving the added permissions directly is refused (<code>DIRECT_CHANGE_NEEDS_REQUEST</code>):
     * send a <code>role_change</code> request instead.
     *
     * @return the value, never null
     */
    public Boolean needsRequest() {
        return Utils.required(needsRequest, "needs_request");
    }

    /**
     * Open requests for the role that would then need the sensitive rule.
     *
     * @return the value, never null
     */
    public Integer openRequestsReclassified() {
        return Utils.required(openRequestsReclassified, "open_requests_reclassified");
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
        RoleChangePreview that = (RoleChangePreview) o;
        return Objects.equals(becomesSensitive, that.becomesSensitive)
                && Objects.equals(holders, that.holders)
                && Objects.equals(loseElsewhereHeld, that.loseElsewhereHeld)
                && Objects.equals(needsRequest, that.needsRequest)
                && Objects.equals(openRequestsReclassified, that.openRequestsReclassified)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                becomesSensitive,
                holders,
                loseElsewhereHeld,
                needsRequest,
                openRequestsReclassified,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RoleChangePreview{"
                + "becomesSensitive="
                + becomesSensitive
                + ", holders="
                + holders
                + ", loseElsewhereHeld="
                + loseElsewhereHeld
                + ", needsRequest="
                + needsRequest
                + ", openRequestsReclassified="
                + openRequestsReclassified
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RoleChangePreview}. */
    public static final class Builder {
        private Boolean becomesSensitive;
        private RoleHolders holders;
        private Integer loseElsewhereHeld;
        private Boolean needsRequest;
        private Integer openRequestsReclassified;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The role holds no sensitive permission today and would after the edit.
         *
         * @param becomesSensitive the value
         * @return this builder
         */
        public Builder becomesSensitive(Boolean becomesSensitive) {
            this.becomesSensitive = becomesSensitive;
            return this;
        }

        /**
         * The {@code holders} property.
         *
         * @param holders the value
         * @return this builder
         */
        public Builder holders(RoleHolders holders) {
            this.holders = holders;
            return this;
        }

        /**
         * Holders that keep a removed permission through another allow.
         *
         * @param loseElsewhereHeld the value
         * @return this builder
         */
        public Builder loseElsewhereHeld(Integer loseElsewhereHeld) {
            this.loseElsewhereHeld = loseElsewhereHeld;
            return this;
        }

        /**
         * Saving the added permissions directly is refused (<code>DIRECT_CHANGE_NEEDS_REQUEST
         * </code>): send a <code>role_change</code> request instead.
         *
         * @param needsRequest the value
         * @return this builder
         */
        public Builder needsRequest(Boolean needsRequest) {
            this.needsRequest = needsRequest;
            return this;
        }

        /**
         * Open requests for the role that would then need the sensitive rule.
         *
         * @param openRequestsReclassified the value
         * @return this builder
         */
        public Builder openRequestsReclassified(Integer openRequestsReclassified) {
            this.openRequestsReclassified = openRequestsReclassified;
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
         * The {@code RoleChangePreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RoleChangePreview build() {
            Utils.checkRequired(becomesSensitive, "becomes_sensitive");
            Utils.checkRequired(holders, "holders");
            Utils.checkRequired(loseElsewhereHeld, "lose_elsewhere_held");
            Utils.checkRequired(needsRequest, "needs_request");
            Utils.checkRequired(openRequestsReclassified, "open_requests_reclassified");
            return new RoleChangePreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code RoleChangePreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RoleChangePreview fromJson(String json) {
        return Utils.parse(json, RoleChangePreview.class);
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
