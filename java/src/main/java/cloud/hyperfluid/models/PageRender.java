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
 * The render of a crawled page: <code>GET …/builds/{build_id}/renders/{screen}/default/{width}.png
 * </code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PageRender {
    @JsonProperty("build_id")
    private UUID buildId;

    @JsonProperty("dom_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> domHash = JsonField.missing();

    @JsonProperty("screen")
    private String screen;

    @JsonProperty("width")
    private Integer width;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PageRender() {}

    private PageRender(Builder builder) {
        this.buildId = builder.buildId;
        this.domHash = builder.domHash;
        this.screen = builder.screen;
        this.width = builder.width;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PageRender}.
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
        builder.buildId = buildId;
        builder.domHash = domHash;
        builder.screen = screen;
        builder.width = width;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build_id} property.
     *
     * @return the value, never null
     */
    public UUID buildId() {
        return Utils.required(buildId, "build_id");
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
     * The page's slot in the crawl (<code>p01</code>), the render's screen.
     *
     * @return the value, never null
     */
    public String screen() {
        return Utils.required(screen, "screen");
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
        PageRender that = (PageRender) o;
        return Objects.equals(buildId, that.buildId)
                && Objects.equals(domHash, that.domHash)
                && Objects.equals(screen, that.screen)
                && Objects.equals(width, that.width)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildId, domHash, screen, width, additionalProperties);
    }

    @Override
    public String toString() {
        return "PageRender{"
                + "buildId="
                + buildId
                + ", domHash="
                + domHash
                + ", screen="
                + screen
                + ", width="
                + width
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PageRender}. */
    public static final class Builder {
        private UUID buildId;
        private JsonField<String> domHash = JsonField.missing();
        private String screen;
        private Integer width;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build_id} property.
         *
         * @param buildId the value
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = buildId;
            return this;
        }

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
         * The page's slot in the crawl (<code>p01</code>), the render's screen.
         *
         * @param screen the value
         * @return this builder
         */
        public Builder screen(String screen) {
            this.screen = screen;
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
         * The {@code PageRender}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PageRender build() {
            Utils.checkRequired(buildId, "build_id");
            Utils.checkRequired(screen, "screen");
            Utils.checkRequired(width, "width");
            return new PageRender(this);
        }
    }

    /**
     * Parse {@code json} as {@code PageRender}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PageRender fromJson(String json) {
        return Utils.parse(json, PageRender.class);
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
