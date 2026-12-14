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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the Preview's app answers about being framed: the page frames it unless these refuse.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviewFrameView {
    @JsonProperty("checked_at")
    private OffsetDateTime checkedAt;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("frame_ancestors")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> frameAncestors = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> status = JsonField.missing();

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    @JsonProperty("x_frame_options")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> xFrameOptions = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviewFrameView() {}

    private PreviewFrameView(Builder builder) {
        this.checkedAt = builder.checkedAt;
        this.error = builder.error;
        this.frameAncestors = builder.frameAncestors;
        this.status = builder.status;
        this.url = builder.url;
        this.xFrameOptions = builder.xFrameOptions;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviewFrameView}.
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
        builder.checkedAt = checkedAt;
        builder.error = error;
        builder.frameAncestors = frameAncestors;
        builder.status = status;
        builder.url = url;
        builder.xFrameOptions = xFrameOptions;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code checked_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime checkedAt() {
        return Utils.required(checkedAt, "checked_at");
    }

    /**
     * Why it could not be asked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The <code>frame-ancestors</code> directive of its <code>Content-Security-Policy</code>, as
     * sent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> frameAncestors() {
        return frameAncestors.asOptional();
    }

    /**
     * The status <code>GET /</code> answered with; absent when it was not asked or not reached.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> status() {
        return status.asOptional();
    }

    /**
     * The Preview's address, when it runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> url() {
        return url.asOptional();
    }

    /**
     * The <code>X-Frame-Options</code> header, as sent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> xFrameOptions() {
        return xFrameOptions.asOptional();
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
        PreviewFrameView that = (PreviewFrameView) o;
        return Objects.equals(checkedAt, that.checkedAt)
                && Objects.equals(error, that.error)
                && Objects.equals(frameAncestors, that.frameAncestors)
                && Objects.equals(status, that.status)
                && Objects.equals(url, that.url)
                && Objects.equals(xFrameOptions, that.xFrameOptions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                checkedAt, error, frameAncestors, status, url, xFrameOptions, additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviewFrameView{"
                + "checkedAt="
                + checkedAt
                + ", error="
                + error
                + ", frameAncestors="
                + frameAncestors
                + ", status="
                + status
                + ", url="
                + url
                + ", xFrameOptions="
                + xFrameOptions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviewFrameView}. */
    public static final class Builder {
        private OffsetDateTime checkedAt;
        private JsonField<String> error = JsonField.missing();
        private JsonField<String> frameAncestors = JsonField.missing();
        private JsonField<Integer> status = JsonField.missing();
        private JsonField<String> url = JsonField.missing();
        private JsonField<String> xFrameOptions = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code checked_at} property.
         *
         * @param checkedAt the value
         * @return this builder
         */
        public Builder checkedAt(OffsetDateTime checkedAt) {
            this.checkedAt = checkedAt;
            return this;
        }

        /**
         * Why it could not be asked.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The <code>frame-ancestors</code> directive of its <code>Content-Security-Policy</code>,
         * as sent.
         *
         * @param frameAncestors the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder frameAncestors(String frameAncestors) {
            this.frameAncestors = JsonField.ofNullable(frameAncestors);
            return this;
        }

        /**
         * The status <code>GET /</code> answered with; absent when it was not asked or not reached.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(Integer status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * The Preview's address, when it runs.
         *
         * @param url the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder url(String url) {
            this.url = JsonField.ofNullable(url);
            return this;
        }

        /**
         * The <code>X-Frame-Options</code> header, as sent.
         *
         * @param xFrameOptions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder xFrameOptions(String xFrameOptions) {
            this.xFrameOptions = JsonField.ofNullable(xFrameOptions);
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
         * The {@code PreviewFrameView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviewFrameView build() {
            Utils.checkRequired(checkedAt, "checked_at");
            return new PreviewFrameView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviewFrameView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PreviewFrameView fromJson(String json) {
        return Utils.parse(json, PreviewFrameView.class);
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
