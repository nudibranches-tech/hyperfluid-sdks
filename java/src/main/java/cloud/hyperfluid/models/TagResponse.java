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
 * One tag with its manifest digest, best-effort size, and platforms.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TagResponse {
    @JsonProperty("digest")
    private String digest;

    @JsonProperty("image_created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> imageCreatedAt = JsonField.missing();

    @JsonProperty("platforms")
    private List<Platform> platforms;

    @JsonProperty("scan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ScanSummary> scan = JsonField.missing();

    @JsonProperty("size_bytes")
    private Long sizeBytes;

    @JsonProperty("tag")
    private String tag;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TagResponse() {}

    private TagResponse(Builder builder) {
        this.digest = builder.digest;
        this.imageCreatedAt = builder.imageCreatedAt;
        this.platforms = Utils.copyList(builder.platforms);
        this.scan = builder.scan;
        this.sizeBytes = builder.sizeBytes;
        this.tag = builder.tag;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TagResponse}.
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
        builder.digest = digest;
        builder.imageCreatedAt = imageCreatedAt;
        builder.platforms = Utils.mutableList(platforms);
        builder.scan = scan;
        builder.sizeBytes = sizeBytes;
        builder.tag = tag;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The manifest content digest (<code>Docker-Content-Digest</code>). Empty if the registry did
     * not return one.
     *
     * @return the value, never null
     */
    public String digest() {
        return Utils.required(digest, "digest");
    }

    /**
     * When the image was **built** — the <code>created</code> field of its config blob.
     *
     * <p>Deliberately not called a push time: distribution's v2 API exposes no push timestamp at
     * all (the tag list returns bare strings and a manifest read carries no <code>Last-Modified
     * </code>), so this builder-stamped instant is the only time available without persisting
     * registry notification events. For a CI-built image it tracks the push closely; a retagged or
     * reproducibly built image can report something much older. <code>None</code> when the config
     * blob could not be read (best-effort), when the builder omitted <code>created</code>, or when
     * it stamped a zero/epoch sentinel.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> imageCreatedAt() {
        return imageCreatedAt.asOptional();
    }

    /**
     * The <code>os</code>/<code>architecture</code> platforms this tag resolves to (Docker-Hub
     * style). For a multi-arch tag this lists every platform in the index; for a single-arch tag it
     * is the one platform read off the config blob, or empty if that best-effort lookup failed.
     * Never fails the tag listing.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Platform>> platforms() {
        return Optional.ofNullable(platforms);
    }

    /**
     * The {@code scan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ScanSummary> scan() {
        return scan.asOptional();
    }

    /**
     * Best-effort stored size of the tag in bytes (<code>config.size + Σ layers[].size</code>). For
     * a multi-arch index/manifest-list this is the **sum across platforms**, deduped by blob digest
     * so a shared layer counts once, with buildx attestation manifests excluded. A child-manifest
     * fetch failure degrades that child to <code>0</code> — hence best-effort, and marked
     * approximate in the usage view's <code>byte_usage_pending</code>.
     *
     * @return the value, never null
     */
    public Long sizeBytes() {
        return Utils.required(sizeBytes, "size_bytes");
    }

    /**
     * The {@code tag} property.
     *
     * @return the value, never null
     */
    public String tag() {
        return Utils.required(tag, "tag");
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
        TagResponse that = (TagResponse) o;
        return Objects.equals(digest, that.digest)
                && Objects.equals(imageCreatedAt, that.imageCreatedAt)
                && Objects.equals(platforms, that.platforms)
                && Objects.equals(scan, that.scan)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(tag, that.tag)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                digest, imageCreatedAt, platforms, scan, sizeBytes, tag, additionalProperties);
    }

    @Override
    public String toString() {
        return "TagResponse{"
                + "digest="
                + digest
                + ", imageCreatedAt="
                + imageCreatedAt
                + ", platforms="
                + platforms
                + ", scan="
                + scan
                + ", sizeBytes="
                + sizeBytes
                + ", tag="
                + tag
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TagResponse}. */
    public static final class Builder {
        private String digest;
        private JsonField<OffsetDateTime> imageCreatedAt = JsonField.missing();
        private List<Platform> platforms;
        private JsonField<ScanSummary> scan = JsonField.missing();
        private Long sizeBytes;
        private String tag;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The manifest content digest (<code>Docker-Content-Digest</code>). Empty if the registry
         * did not return one.
         *
         * @param digest the value
         * @return this builder
         */
        public Builder digest(String digest) {
            this.digest = digest;
            return this;
        }

        /**
         * When the image was **built** — the <code>created</code> field of its config blob.
         *
         * <p>Deliberately not called a push time: distribution's v2 API exposes no push timestamp
         * at all (the tag list returns bare strings and a manifest read carries no <code>
         * Last-Modified</code>), so this builder-stamped instant is the only time available without
         * persisting registry notification events. For a CI-built image it tracks the push closely;
         * a retagged or reproducibly built image can report something much older. <code>None</code>
         * when the config blob could not be read (best-effort), when the builder omitted <code>
         * created</code>, or when it stamped a zero/epoch sentinel.
         *
         * @param imageCreatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageCreatedAt(OffsetDateTime imageCreatedAt) {
            this.imageCreatedAt = JsonField.ofNullable(imageCreatedAt);
            return this;
        }

        /**
         * The <code>os</code>/<code>architecture</code> platforms this tag resolves to (Docker-Hub
         * style). For a multi-arch tag this lists every platform in the index; for a single-arch
         * tag it is the one platform read off the config blob, or empty if that best-effort lookup
         * failed. Never fails the tag listing.
         *
         * @param platforms the value
         * @return this builder
         */
        public Builder platforms(List<Platform> platforms) {
            this.platforms = Utils.mutableList(platforms);
            return this;
        }

        /**
         * Adds an item to {@code platforms}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlatformsItem(Platform item) {
            if (this.platforms == null) {
                this.platforms = new ArrayList<>();
            }
            this.platforms.add(item);
            return this;
        }

        /**
         * The {@code scan} property.
         *
         * @param scan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scan(ScanSummary scan) {
            this.scan = JsonField.ofNullable(scan);
            return this;
        }

        /**
         * Best-effort stored size of the tag in bytes (<code>config.size + Σ layers[].size</code>).
         * For a multi-arch index/manifest-list this is the **sum across platforms**, deduped by
         * blob digest so a shared layer counts once, with buildx attestation manifests excluded. A
         * child-manifest fetch failure degrades that child to <code>0</code> — hence best-effort,
         * and marked approximate in the usage view's <code>byte_usage_pending</code>.
         *
         * @param sizeBytes the value
         * @return this builder
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }

        /**
         * The {@code tag} property.
         *
         * @param tag the value
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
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
         * The {@code TagResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TagResponse build() {
            Utils.checkRequired(digest, "digest");
            Utils.checkRequired(sizeBytes, "size_bytes");
            Utils.checkRequired(tag, "tag");
            return new TagResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TagResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TagResponse fromJson(String json) {
        return Utils.parse(json, TagResponse.class);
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
