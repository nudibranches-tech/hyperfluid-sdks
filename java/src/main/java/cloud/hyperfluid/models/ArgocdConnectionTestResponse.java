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
public final class ArgocdConnectionTestResponse {
    @JsonProperty("argo_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> argoVersion = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdErrorCode> error = JsonField.missing();

    @JsonProperty("ok")
    private Boolean ok;

    @JsonProperty("project_warnings")
    private List<ArgocdProjectWarning> projectWarnings;

    @JsonProperty("tracking_method")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trackingMethod = JsonField.missing();

    @JsonProperty("version_warning")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdVersionWarning> versionWarning = JsonField.missing();

    @JsonProperty("visible_applications")
    private Integer visibleApplications;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdConnectionTestResponse() {}

    private ArgocdConnectionTestResponse(Builder builder) {
        this.argoVersion = builder.argoVersion;
        this.error = builder.error;
        this.ok = builder.ok;
        this.projectWarnings = Utils.copyList(builder.projectWarnings);
        this.trackingMethod = builder.trackingMethod;
        this.versionWarning = builder.versionWarning;
        this.visibleApplications = builder.visibleApplications;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdConnectionTestResponse}.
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
        builder.argoVersion = argoVersion;
        builder.error = error;
        builder.ok = ok;
        builder.projectWarnings = Utils.mutableList(projectWarnings);
        builder.trackingMethod = trackingMethod;
        builder.versionWarning = versionWarning;
        builder.visibleApplications = visibleApplications;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code argo_version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> argoVersion() {
        return argoVersion.asOptional();
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdErrorCode> error() {
        return error.asOptional();
    }

    /**
     * The {@code ok} property.
     *
     * @return the value, never null
     */
    public Boolean ok() {
        return Utils.required(ok, "ok");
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
     * The {@code tracking_method} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trackingMethod() {
        return trackingMethod.asOptional();
    }

    /**
     * The {@code version_warning} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdVersionWarning> versionWarning() {
        return versionWarning.asOptional();
    }

    /**
     * The {@code visible_applications} property.
     *
     * @return the value, never null
     */
    public Integer visibleApplications() {
        return Utils.required(visibleApplications, "visible_applications");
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
        ArgocdConnectionTestResponse that = (ArgocdConnectionTestResponse) o;
        return Objects.equals(argoVersion, that.argoVersion)
                && Objects.equals(error, that.error)
                && Objects.equals(ok, that.ok)
                && Objects.equals(projectWarnings, that.projectWarnings)
                && Objects.equals(trackingMethod, that.trackingMethod)
                && Objects.equals(versionWarning, that.versionWarning)
                && Objects.equals(visibleApplications, that.visibleApplications)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                argoVersion,
                error,
                ok,
                projectWarnings,
                trackingMethod,
                versionWarning,
                visibleApplications,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdConnectionTestResponse{"
                + "argoVersion="
                + argoVersion
                + ", error="
                + error
                + ", ok="
                + ok
                + ", projectWarnings="
                + projectWarnings
                + ", trackingMethod="
                + trackingMethod
                + ", versionWarning="
                + versionWarning
                + ", visibleApplications="
                + visibleApplications
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdConnectionTestResponse}. */
    public static final class Builder {
        private JsonField<String> argoVersion = JsonField.missing();
        private JsonField<ArgocdErrorCode> error = JsonField.missing();
        private Boolean ok;
        private List<ArgocdProjectWarning> projectWarnings;
        private JsonField<String> trackingMethod = JsonField.missing();
        private JsonField<ArgocdVersionWarning> versionWarning = JsonField.missing();
        private Integer visibleApplications;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code argo_version} property.
         *
         * @param argoVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder argoVersion(String argoVersion) {
            this.argoVersion = JsonField.ofNullable(argoVersion);
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(ArgocdErrorCode error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code ok} property.
         *
         * @param ok the value
         * @return this builder
         */
        public Builder ok(Boolean ok) {
            this.ok = ok;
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
         * The {@code tracking_method} property.
         *
         * @param trackingMethod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trackingMethod(String trackingMethod) {
            this.trackingMethod = JsonField.ofNullable(trackingMethod);
            return this;
        }

        /**
         * The {@code version_warning} property.
         *
         * @param versionWarning the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder versionWarning(ArgocdVersionWarning versionWarning) {
            this.versionWarning = JsonField.ofNullable(versionWarning);
            return this;
        }

        /**
         * The {@code visible_applications} property.
         *
         * @param visibleApplications the value
         * @return this builder
         */
        public Builder visibleApplications(Integer visibleApplications) {
            this.visibleApplications = visibleApplications;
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
         * The {@code ArgocdConnectionTestResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdConnectionTestResponse build() {
            Utils.checkRequired(ok, "ok");
            Utils.checkRequired(projectWarnings, "project_warnings");
            Utils.checkRequired(visibleApplications, "visible_applications");
            return new ArgocdConnectionTestResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdConnectionTestResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdConnectionTestResponse fromJson(String json) {
        return Utils.parse(json, ArgocdConnectionTestResponse.class);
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
