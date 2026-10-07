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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AtlasSaveEntry {
    @JsonProperty("body")
    private String body;

    @JsonProperty("doc_id")
    private String docId;

    @JsonProperty("doc_ids")
    private List<String> docIds;

    @JsonProperty("expected_revision")
    private Long expectedRevision;

    @JsonProperty("kind")
    private AtlasEntryKind kind;

    @JsonProperty("section_id")
    private String sectionId;

    @JsonProperty("status")
    private AtlasStatus status;

    @JsonProperty("title")
    private String title;

    @JsonProperty("visibility")
    private AtlasVisibility visibility;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasSaveEntry() {}

    private AtlasSaveEntry(Builder builder) {
        this.body = builder.body;
        this.docId = builder.docId;
        this.docIds = Utils.copyList(builder.docIds);
        this.expectedRevision = builder.expectedRevision;
        this.kind = builder.kind;
        this.sectionId = builder.sectionId;
        this.status = builder.status;
        this.title = builder.title;
        this.visibility = builder.visibility;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasSaveEntry}.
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
        builder.body = body;
        builder.docId = docId;
        builder.docIds = Utils.mutableList(docIds);
        builder.expectedRevision = expectedRevision;
        builder.kind = kind;
        builder.sectionId = sectionId;
        builder.status = status;
        builder.title = title;
        builder.visibility = visibility;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code body} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> body() {
        return Optional.ofNullable(body);
    }

    /**
     * The {@code doc_id} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> docId() {
        return Optional.ofNullable(docId);
    }

    /**
     * The {@code doc_ids} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> docIds() {
        return Optional.ofNullable(docIds);
    }

    /**
     * The {@code expected_revision} property.
     *
     * @return the value, never null
     */
    public Long expectedRevision() {
        return Utils.required(expectedRevision, "expected_revision");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public AtlasEntryKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code section_id} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> sectionId() {
        return Optional.ofNullable(sectionId);
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset
     */
    public Optional<AtlasStatus> status() {
        return Optional.ofNullable(status);
    }

    /**
     * The {@code title} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> title() {
        return Optional.ofNullable(title);
    }

    /**
     * The {@code visibility} property.
     *
     * @return the value, empty when unset
     */
    public Optional<AtlasVisibility> visibility() {
        return Optional.ofNullable(visibility);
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
        AtlasSaveEntry that = (AtlasSaveEntry) o;
        return Objects.equals(body, that.body)
                && Objects.equals(docId, that.docId)
                && Objects.equals(docIds, that.docIds)
                && Objects.equals(expectedRevision, that.expectedRevision)
                && Objects.equals(kind, that.kind)
                && Objects.equals(sectionId, that.sectionId)
                && Objects.equals(status, that.status)
                && Objects.equals(title, that.title)
                && Objects.equals(visibility, that.visibility)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                body,
                docId,
                docIds,
                expectedRevision,
                kind,
                sectionId,
                status,
                title,
                visibility,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasSaveEntry{"
                + "body="
                + body
                + ", docId="
                + docId
                + ", docIds="
                + docIds
                + ", expectedRevision="
                + expectedRevision
                + ", kind="
                + kind
                + ", sectionId="
                + sectionId
                + ", status="
                + status
                + ", title="
                + title
                + ", visibility="
                + visibility
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasSaveEntry}. */
    public static final class Builder {
        private String body;
        private String docId;
        private List<String> docIds;
        private Long expectedRevision;
        private AtlasEntryKind kind;
        private String sectionId;
        private AtlasStatus status;
        private String title;
        private AtlasVisibility visibility;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code body} property.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * The {@code doc_id} property.
         *
         * @param docId the value
         * @return this builder
         */
        public Builder docId(String docId) {
            this.docId = docId;
            return this;
        }

        /**
         * The {@code doc_ids} property.
         *
         * @param docIds the value
         * @return this builder
         */
        public Builder docIds(List<String> docIds) {
            this.docIds = Utils.mutableList(docIds);
            return this;
        }

        /**
         * Adds an item to {@code doc_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDocIdsItem(String item) {
            if (this.docIds == null) {
                this.docIds = new ArrayList<>();
            }
            this.docIds.add(item);
            return this;
        }

        /**
         * The {@code expected_revision} property.
         *
         * @param expectedRevision the value
         * @return this builder
         */
        public Builder expectedRevision(Long expectedRevision) {
            this.expectedRevision = expectedRevision;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(AtlasEntryKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code section_id} property.
         *
         * @param sectionId the value
         * @return this builder
         */
        public Builder sectionId(String sectionId) {
            this.sectionId = sectionId;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(AtlasStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code visibility} property.
         *
         * @param visibility the value
         * @return this builder
         */
        public Builder visibility(AtlasVisibility visibility) {
            this.visibility = visibility;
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
         * The {@code AtlasSaveEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasSaveEntry build() {
            Utils.checkRequired(expectedRevision, "expected_revision");
            Utils.checkRequired(kind, "kind");
            return new AtlasSaveEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasSaveEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasSaveEntry fromJson(String json) {
        return Utils.parse(json, AtlasSaveEntry.class);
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
