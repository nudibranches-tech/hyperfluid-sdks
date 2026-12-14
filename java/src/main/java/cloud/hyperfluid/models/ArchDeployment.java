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
import java.util.UUID;

/**
 * Where the product runs now: a Change's Preview, Staging, Production.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchDeployment {
    @JsonProperty("by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> by = JsonField.missing();

    @JsonProperty("change")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChangeRef> change = JsonField.missing();

    @JsonProperty("digests")
    private Map<String, String> digests;

    @JsonProperty("image_digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageDigest = JsonField.missing();

    @JsonProperty("place")
    private DeploymentPlace place;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseRef> release = JsonField.missing();

    @JsonProperty("since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> since = JsonField.missing();

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    @JsonProperty("volume_size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeSize = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchDeployment() {}

    private ArchDeployment(Builder builder) {
        this.by = builder.by;
        this.change = builder.change;
        this.digests = Utils.copyMap(builder.digests);
        this.imageDigest = builder.imageDigest;
        this.place = builder.place;
        this.ready = builder.ready;
        this.release = builder.release;
        this.since = builder.since;
        this.url = builder.url;
        this.volumeSize = builder.volumeSize;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchDeployment}.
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
        builder.by = by;
        builder.change = change;
        builder.digests = Utils.mutableMap(digests);
        builder.imageDigest = imageDigest;
        builder.place = place;
        builder.ready = ready;
        builder.release = release;
        builder.since = since;
        builder.url = url;
        builder.volumeSize = volumeSize;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> by() {
        return by.asOptional();
    }

    /**
     * The {@code change} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChangeRef> change() {
        return change.asOptional();
    }

    /**
     * Staging and Production: the image digest of every part of the pinned release, by part.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> digests() {
        return Optional.ofNullable(digests);
    }

    /**
     * The entry part's image digest.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageDigest() {
        return imageDigest.asOptional();
    }

    /**
     * The {@code place} property.
     *
     * @return the value, never null
     */
    public DeploymentPlace place() {
        return Utils.required(place, "place");
    }

    /**
     * A Preview still being deployed is not ready.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseRef> release() {
        return release.asOptional();
    }

    /**
     * The {@code since} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> since() {
        return since.asOptional();
    }

    /**
     * The {@code url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> url() {
        return url.asOptional();
    }

    /**
     * The {@code volume_size} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeSize() {
        return volumeSize.asOptional();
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
        ArchDeployment that = (ArchDeployment) o;
        return Objects.equals(by, that.by)
                && Objects.equals(change, that.change)
                && Objects.equals(digests, that.digests)
                && Objects.equals(imageDigest, that.imageDigest)
                && Objects.equals(place, that.place)
                && Objects.equals(ready, that.ready)
                && Objects.equals(release, that.release)
                && Objects.equals(since, that.since)
                && Objects.equals(url, that.url)
                && Objects.equals(volumeSize, that.volumeSize)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                by,
                change,
                digests,
                imageDigest,
                place,
                ready,
                release,
                since,
                url,
                volumeSize,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchDeployment{"
                + "by="
                + by
                + ", change="
                + change
                + ", digests="
                + digests
                + ", imageDigest="
                + imageDigest
                + ", place="
                + place
                + ", ready="
                + ready
                + ", release="
                + release
                + ", since="
                + since
                + ", url="
                + url
                + ", volumeSize="
                + volumeSize
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchDeployment}. */
    public static final class Builder {
        private JsonField<UUID> by = JsonField.missing();
        private JsonField<ChangeRef> change = JsonField.missing();
        private Map<String, String> digests;
        private JsonField<String> imageDigest = JsonField.missing();
        private DeploymentPlace place;
        private Boolean ready;
        private JsonField<ReleaseRef> release = JsonField.missing();
        private JsonField<OffsetDateTime> since = JsonField.missing();
        private JsonField<String> url = JsonField.missing();
        private JsonField<String> volumeSize = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code by} property.
         *
         * @param by the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = JsonField.ofNullable(by);
            return this;
        }

        /**
         * The {@code change} property.
         *
         * @param change the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder change(ChangeRef change) {
            this.change = JsonField.ofNullable(change);
            return this;
        }

        /**
         * Staging and Production: the image digest of every part of the pinned release, by part.
         *
         * @param digests the value
         * @return this builder
         */
        public Builder digests(Map<String, String> digests) {
            this.digests = Utils.mutableMap(digests);
            return this;
        }

        /**
         * Puts an entry in {@code digests}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDigestsItem(String key, String item) {
            if (this.digests == null) {
                this.digests = new LinkedHashMap<>();
            }
            this.digests.put(key, item);
            return this;
        }

        /**
         * The entry part's image digest.
         *
         * @param imageDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageDigest(String imageDigest) {
            this.imageDigest = JsonField.ofNullable(imageDigest);
            return this;
        }

        /**
         * The {@code place} property.
         *
         * @param place the value
         * @return this builder
         */
        public Builder place(DeploymentPlace place) {
            this.place = place;
            return this;
        }

        /**
         * A Preview still being deployed is not ready.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code release} property.
         *
         * @param release the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder release(ReleaseRef release) {
            this.release = JsonField.ofNullable(release);
            return this;
        }

        /**
         * The {@code since} property.
         *
         * @param since the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = JsonField.ofNullable(since);
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder url(String url) {
            this.url = JsonField.ofNullable(url);
            return this;
        }

        /**
         * The {@code volume_size} property.
         *
         * @param volumeSize the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeSize(String volumeSize) {
            this.volumeSize = JsonField.ofNullable(volumeSize);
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
         * The {@code ArchDeployment}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchDeployment build() {
            Utils.checkRequired(place, "place");
            Utils.checkRequired(ready, "ready");
            return new ArchDeployment(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchDeployment}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchDeployment fromJson(String json) {
        return Utils.parse(json, ArchDeployment.class);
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
