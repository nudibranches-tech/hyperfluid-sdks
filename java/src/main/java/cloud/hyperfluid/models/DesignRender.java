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
 * One render of a screen-state at one width. <code>status</code> absent: the capture holds no row
 * for it (shown "—", "not recorded").
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignRender {
    @JsonProperty("dom_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> domHash = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RenderStatus> status = JsonField.missing();

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    @JsonProperty("width")
    private Integer width;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignRender() {}

    private DesignRender(Builder builder) {
        this.domHash = builder.domHash;
        this.reason = builder.reason;
        this.status = builder.status;
        this.url = builder.url;
        this.width = builder.width;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignRender}.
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
        builder.domHash = domHash;
        builder.reason = reason;
        builder.status = status;
        builder.url = url;
        builder.width = width;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dom_hash} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> domHash() {
        return domHash.asOptional();
    }

    /**
     * Why it was not rendered (<code>no_sign_in</code>, <code>no_fixture</code>, <code>not_found
     * </code>, <code>no_path</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RenderStatus> status() {
        return status.asOptional();
    }

    /**
     * Where the console streams it from, once captured.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> url() {
        return url.asOptional();
    }

    /**
     * The {@code width} property.
     *
     * @return the value, never null
     */
    public Integer width() {
        return Utils.required(width, "width");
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
        DesignRender that = (DesignRender) o;
        return Objects.equals(domHash, that.domHash)
                && Objects.equals(reason, that.reason)
                && Objects.equals(status, that.status)
                && Objects.equals(url, that.url)
                && Objects.equals(width, that.width)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(domHash, reason, status, url, width, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignRender{"
                + "domHash="
                + domHash
                + ", reason="
                + reason
                + ", status="
                + status
                + ", url="
                + url
                + ", width="
                + width
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignRender}. */
    public static final class Builder {
        private JsonField<String> domHash = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<RenderStatus> status = JsonField.missing();
        private JsonField<String> url = JsonField.missing();
        private Integer width;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dom_hash} property.
         *
         * @param domHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder domHash(String domHash) {
            this.domHash = JsonField.ofNullable(domHash);
            return this;
        }

        /**
         * Why it was not rendered (<code>no_sign_in</code>, <code>no_fixture</code>, <code>
         * not_found</code>, <code>no_path</code>).
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(RenderStatus status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * Where the console streams it from, once captured.
         *
         * @param url the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder url(String url) {
            this.url = JsonField.ofNullable(url);
            return this;
        }

        /**
         * The {@code width} property.
         *
         * @param width the value
         * @return this builder
         */
        public Builder width(Integer width) {
            this.width = width;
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
         * The {@code DesignRender}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignRender build() {
            Utils.checkRequired(width, "width");
            return new DesignRender(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignRender}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignRender fromJson(String json) {
        return Utils.parse(json, DesignRender.class);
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
