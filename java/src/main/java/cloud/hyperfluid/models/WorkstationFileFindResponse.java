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

/**
 * The files of one clone whose path matches the query.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationFileFindResponse {
    @JsonProperty("matches")
    private List<WorkstationFile> matches;

    @JsonProperty("repo")
    private String repo;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationFileFindResponse() {}

    private WorkstationFileFindResponse(Builder builder) {
        this.matches = Utils.copyList(builder.matches);
        this.repo = builder.repo;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationFileFindResponse}.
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
        builder.matches = Utils.mutableList(matches);
        builder.repo = repo;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Repo-relative paths, in the order git lists them (the client ranks).
     *
     * @return the value, never null
     */
    public List<WorkstationFile> matches() {
        return Utils.required(matches, "matches");
    }

    /**
     * The clone dir the paths are relative to.
     *
     * @return the value, never null
     */
    public String repo() {
        return Utils.required(repo, "repo");
    }

    /**
     * More files matched than <code>limit</code>.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        WorkstationFileFindResponse that = (WorkstationFileFindResponse) o;
        return Objects.equals(matches, that.matches)
                && Objects.equals(repo, that.repo)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matches, repo, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationFileFindResponse{"
                + "matches="
                + matches
                + ", repo="
                + repo
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationFileFindResponse}. */
    public static final class Builder {
        private List<WorkstationFile> matches;
        private String repo;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Repo-relative paths, in the order git lists them (the client ranks).
         *
         * @param matches the value
         * @return this builder
         */
        public Builder matches(List<WorkstationFile> matches) {
            this.matches = Utils.mutableList(matches);
            return this;
        }

        /**
         * Adds an item to {@code matches}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMatchesItem(WorkstationFile item) {
            if (this.matches == null) {
                this.matches = new ArrayList<>();
            }
            this.matches.add(item);
            return this;
        }

        /**
         * The clone dir the paths are relative to.
         *
         * @param repo the value
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = repo;
            return this;
        }

        /**
         * More files matched than <code>limit</code>.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code WorkstationFileFindResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationFileFindResponse build() {
            Utils.checkRequired(matches, "matches");
            Utils.checkRequired(repo, "repo");
            Utils.checkRequired(truncated, "truncated");
            return new WorkstationFileFindResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationFileFindResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationFileFindResponse fromJson(String json) {
        return Utils.parse(json, WorkstationFileFindResponse.class);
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
