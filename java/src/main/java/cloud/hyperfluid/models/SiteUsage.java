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

/**
 * Tokens and requests served by one site for one reason, in a window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SiteUsage {
    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("request_count")
    private Long requestCount;

    @JsonProperty("route_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> routeReason = JsonField.missing();

    @JsonProperty("site")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> site = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SiteUsage() {}

    private SiteUsage(Builder builder) {
        this.inputTokens = builder.inputTokens;
        this.outputTokens = builder.outputTokens;
        this.requestCount = builder.requestCount;
        this.routeReason = builder.routeReason;
        this.site = builder.site;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SiteUsage}.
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
        builder.inputTokens = inputTokens;
        builder.outputTokens = outputTokens;
        builder.requestCount = requestCount;
        builder.routeReason = routeReason;
        builder.site = site;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code input_tokens} property.
     *
     * @return the value, never null
     */
    public Long inputTokens() {
        return Utils.required(inputTokens, "input_tokens");
    }

    /**
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
    }

    /**
     * The {@code request_count} property.
     *
     * @return the value, never null
     */
    public Long requestCount() {
        return Utils.required(requestCount, "request_count");
    }

    /**
     * <code>home</code>, <code>overflow_saturated</code>, <code>overflow_unhealthy</code>, <code>
     * constraint</code> or <code>fallback</code>. Absent like <code>site</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> routeReason() {
        return routeReason.asOptional();
    }

    /**
     * The site's public alias. Absent: usage the gateway did not attribute to a site (federation
     * off, or before it was turned on).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> site() {
        return site.asOptional();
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
        SiteUsage that = (SiteUsage) o;
        return Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(requestCount, that.requestCount)
                && Objects.equals(routeReason, that.routeReason)
                && Objects.equals(site, that.site)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                inputTokens, outputTokens, requestCount, routeReason, site, additionalProperties);
    }

    @Override
    public String toString() {
        return "SiteUsage{"
                + "inputTokens="
                + inputTokens
                + ", outputTokens="
                + outputTokens
                + ", requestCount="
                + requestCount
                + ", routeReason="
                + routeReason
                + ", site="
                + site
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SiteUsage}. */
    public static final class Builder {
        private Long inputTokens;
        private Long outputTokens;
        private Long requestCount;
        private JsonField<String> routeReason = JsonField.missing();
        private JsonField<String> site = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code input_tokens} property.
         *
         * @param inputTokens the value
         * @return this builder
         */
        public Builder inputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }

        /**
         * The {@code output_tokens} property.
         *
         * @param outputTokens the value
         * @return this builder
         */
        public Builder outputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }

        /**
         * The {@code request_count} property.
         *
         * @param requestCount the value
         * @return this builder
         */
        public Builder requestCount(Long requestCount) {
            this.requestCount = requestCount;
            return this;
        }

        /**
         * <code>home</code>, <code>overflow_saturated</code>, <code>overflow_unhealthy</code>,
         * <code>constraint</code> or <code>fallback</code>. Absent like <code>site</code>.
         *
         * @param routeReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder routeReason(String routeReason) {
            this.routeReason = JsonField.ofNullable(routeReason);
            return this;
        }

        /**
         * The site's public alias. Absent: usage the gateway did not attribute to a site
         * (federation off, or before it was turned on).
         *
         * @param site the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder site(String site) {
            this.site = JsonField.ofNullable(site);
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
         * The {@code SiteUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SiteUsage build() {
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(requestCount, "request_count");
            return new SiteUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code SiteUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SiteUsage fromJson(String json) {
        return Utils.parse(json, SiteUsage.class);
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
