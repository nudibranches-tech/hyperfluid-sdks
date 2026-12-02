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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdConnectionSummary {
    @JsonProperty("host")
    private String host;

    @JsonProperty("project")
    private String project;

    @JsonProperty("project_warnings")
    private List<ArgocdProjectWarning> projectWarnings;

    @JsonProperty("ui_base_url")
    private String uiBaseUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdConnectionSummary() {}

    private ArgocdConnectionSummary(Builder builder) {
        this.host = builder.host;
        this.project = builder.project;
        this.projectWarnings = Utils.copyList(builder.projectWarnings);
        this.uiBaseUrl = builder.uiBaseUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdConnectionSummary}.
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
        builder.host = host;
        builder.project = project;
        builder.projectWarnings = Utils.mutableList(projectWarnings);
        builder.uiBaseUrl = uiBaseUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code host} property.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
    }

    /**
     * The {@code project} property.
     *
     * @return the value, never null
     */
    public String project() {
        return Utils.required(project, "project");
    }

    /**
     * The {@code project_warnings} property.
     *
     * @return the value, never null
     */
    public List<ArgocdProjectWarning> projectWarnings() {
        return Utils.required(projectWarnings, "project_warnings");
    }

    /**
     * The {@code ui_base_url} property.
     *
     * @return the value, never null
     */
    public String uiBaseUrl() {
        return Utils.required(uiBaseUrl, "ui_base_url");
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
        ArgocdConnectionSummary that = (ArgocdConnectionSummary) o;
        return Objects.equals(host, that.host)
                && Objects.equals(project, that.project)
                && Objects.equals(projectWarnings, that.projectWarnings)
                && Objects.equals(uiBaseUrl, that.uiBaseUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, project, projectWarnings, uiBaseUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdConnectionSummary{"
                + "host="
                + host
                + ", project="
                + project
                + ", projectWarnings="
                + projectWarnings
                + ", uiBaseUrl="
                + uiBaseUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdConnectionSummary}. */
    public static final class Builder {
        private String host;
        private String project;
        private List<ArgocdProjectWarning> projectWarnings;
        private String uiBaseUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code host} property.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * The {@code project} property.
         *
         * @param project the value
         * @return this builder
         */
        public Builder project(String project) {
            this.project = project;
            return this;
        }

        /**
         * The {@code project_warnings} property.
         *
         * @param projectWarnings the value
         * @return this builder
         */
        public Builder projectWarnings(List<ArgocdProjectWarning> projectWarnings) {
            this.projectWarnings = Utils.mutableList(projectWarnings);
            return this;
        }

        /**
         * Adds an item to {@code project_warnings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProjectWarningsItem(ArgocdProjectWarning item) {
            if (this.projectWarnings == null) {
                this.projectWarnings = new ArrayList<>();
            }
            this.projectWarnings.add(item);
            return this;
        }

        /**
         * The {@code ui_base_url} property.
         *
         * @param uiBaseUrl the value
         * @return this builder
         */
        public Builder uiBaseUrl(String uiBaseUrl) {
            this.uiBaseUrl = uiBaseUrl;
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
         * The {@code ArgocdConnectionSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdConnectionSummary build() {
            Utils.checkRequired(host, "host");
            Utils.checkRequired(project, "project");
            Utils.checkRequired(projectWarnings, "project_warnings");
            Utils.checkRequired(uiBaseUrl, "ui_base_url");
            return new ArgocdConnectionSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdConnectionSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdConnectionSummary fromJson(String json) {
        return Utils.parse(json, ArgocdConnectionSummary.class);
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
