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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdConnectionResponse {
    @JsonProperty("argo_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> argoVersion = JsonField.missing();

    @JsonProperty("ca_sha256")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> caSha256 = JsonField.missing();

    @JsonProperty("destination_server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationServer = JsonField.missing();

    @JsonProperty("last_check_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastCheckAt = JsonField.missing();

    @JsonProperty("last_check_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdErrorCode> lastCheckError = JsonField.missing();

    @JsonProperty("open_records")
    private List<ArgocdOpenRecord> openRecords;

    @JsonProperty("project")
    private String project;

    @JsonProperty("project_checked_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> projectCheckedAt = JsonField.missing();

    @JsonProperty("project_warnings")
    private List<ArgocdProjectWarning> projectWarnings;

    @JsonProperty("token_expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> tokenExpiresAt = JsonField.missing();

    @JsonProperty("token_last4")
    private String tokenLast4;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("url")
    private String url;

    @JsonProperty("version_warning")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdVersionWarning> versionWarning = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdConnectionResponse() {}

    private ArgocdConnectionResponse(Builder builder) {
        this.argoVersion = builder.argoVersion;
        this.caSha256 = builder.caSha256;
        this.destinationServer = builder.destinationServer;
        this.lastCheckAt = builder.lastCheckAt;
        this.lastCheckError = builder.lastCheckError;
        this.openRecords = Utils.copyList(builder.openRecords);
        this.project = builder.project;
        this.projectCheckedAt = builder.projectCheckedAt;
        this.projectWarnings = Utils.copyList(builder.projectWarnings);
        this.tokenExpiresAt = builder.tokenExpiresAt;
        this.tokenLast4 = builder.tokenLast4;
        this.updatedAt = builder.updatedAt;
        this.url = builder.url;
        this.versionWarning = builder.versionWarning;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdConnectionResponse}.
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
        builder.caSha256 = caSha256;
        builder.destinationServer = destinationServer;
        builder.lastCheckAt = lastCheckAt;
        builder.lastCheckError = lastCheckError;
        builder.openRecords = Utils.mutableList(openRecords);
        builder.project = project;
        builder.projectCheckedAt = projectCheckedAt;
        builder.projectWarnings = Utils.mutableList(projectWarnings);
        builder.tokenExpiresAt = tokenExpiresAt;
        builder.tokenLast4 = tokenLast4;
        builder.updatedAt = updatedAt;
        builder.url = url;
        builder.versionWarning = versionWarning;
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
     * SHA-256 of the CA the connection trusts; the CA itself is never returned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> caSha256() {
        return caSha256.asOptional();
    }

    /**
     * The {@code destination_server} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationServer() {
        return destinationServer.asOptional();
    }

    /**
     * The {@code last_check_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastCheckAt() {
        return lastCheckAt.asOptional();
    }

    /**
     * The {@code last_check_error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdErrorCode> lastCheckError() {
        return lastCheckError.asOptional();
    }

    /**
     * The {@code open_records} property.
     *
     * @return the value, never null
     */
    public List<ArgocdOpenRecord> openRecords() {
        return Utils.required(openRecords, "open_records");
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
     * The {@code project_checked_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> projectCheckedAt() {
        return projectCheckedAt.asOptional();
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
     * The {@code token_expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> tokenExpiresAt() {
        return tokenExpiresAt.asOptional();
    }

    /**
     * The {@code token_last4} property.
     *
     * @return the value, never null
     */
    public String tokenLast4() {
        return Utils.required(tokenLast4, "token_last4");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        ArgocdConnectionResponse that = (ArgocdConnectionResponse) o;
        return Objects.equals(argoVersion, that.argoVersion)
                && Objects.equals(caSha256, that.caSha256)
                && Objects.equals(destinationServer, that.destinationServer)
                && Objects.equals(lastCheckAt, that.lastCheckAt)
                && Objects.equals(lastCheckError, that.lastCheckError)
                && Objects.equals(openRecords, that.openRecords)
                && Objects.equals(project, that.project)
                && Objects.equals(projectCheckedAt, that.projectCheckedAt)
                && Objects.equals(projectWarnings, that.projectWarnings)
                && Objects.equals(tokenExpiresAt, that.tokenExpiresAt)
                && Objects.equals(tokenLast4, that.tokenLast4)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(url, that.url)
                && Objects.equals(versionWarning, that.versionWarning)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                argoVersion,
                caSha256,
                destinationServer,
                lastCheckAt,
                lastCheckError,
                openRecords,
                project,
                projectCheckedAt,
                projectWarnings,
                tokenExpiresAt,
                tokenLast4,
                updatedAt,
                url,
                versionWarning,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdConnectionResponse{"
                + "argoVersion="
                + argoVersion
                + ", caSha256="
                + caSha256
                + ", destinationServer="
                + destinationServer
                + ", lastCheckAt="
                + lastCheckAt
                + ", lastCheckError="
                + lastCheckError
                + ", openRecords="
                + openRecords
                + ", project="
                + project
                + ", projectCheckedAt="
                + projectCheckedAt
                + ", projectWarnings="
                + projectWarnings
                + ", tokenExpiresAt="
                + tokenExpiresAt
                + ", tokenLast4="
                + tokenLast4
                + ", updatedAt="
                + updatedAt
                + ", url="
                + url
                + ", versionWarning="
                + versionWarning
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdConnectionResponse}. */
    public static final class Builder {
        private JsonField<String> argoVersion = JsonField.missing();
        private JsonField<String> caSha256 = JsonField.missing();
        private JsonField<String> destinationServer = JsonField.missing();
        private JsonField<OffsetDateTime> lastCheckAt = JsonField.missing();
        private JsonField<ArgocdErrorCode> lastCheckError = JsonField.missing();
        private List<ArgocdOpenRecord> openRecords;
        private String project;
        private JsonField<OffsetDateTime> projectCheckedAt = JsonField.missing();
        private List<ArgocdProjectWarning> projectWarnings;
        private JsonField<OffsetDateTime> tokenExpiresAt = JsonField.missing();
        private String tokenLast4;
        private OffsetDateTime updatedAt;
        private String url;
        private JsonField<ArgocdVersionWarning> versionWarning = JsonField.missing();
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
         * SHA-256 of the CA the connection trusts; the CA itself is never returned.
         *
         * @param caSha256 the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder caSha256(String caSha256) {
            this.caSha256 = JsonField.ofNullable(caSha256);
            return this;
        }

        /**
         * The {@code destination_server} property.
         *
         * @param destinationServer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationServer(String destinationServer) {
            this.destinationServer = JsonField.ofNullable(destinationServer);
            return this;
        }

        /**
         * The {@code last_check_at} property.
         *
         * @param lastCheckAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastCheckAt(OffsetDateTime lastCheckAt) {
            this.lastCheckAt = JsonField.ofNullable(lastCheckAt);
            return this;
        }

        /**
         * The {@code last_check_error} property.
         *
         * @param lastCheckError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastCheckError(ArgocdErrorCode lastCheckError) {
            this.lastCheckError = JsonField.ofNullable(lastCheckError);
            return this;
        }

        /**
         * The {@code open_records} property.
         *
         * @param openRecords the value
         * @return this builder
         */
        public Builder openRecords(List<ArgocdOpenRecord> openRecords) {
            this.openRecords = Utils.mutableList(openRecords);
            return this;
        }

        /**
         * Adds an item to {@code open_records}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOpenRecordsItem(ArgocdOpenRecord item) {
            if (this.openRecords == null) {
                this.openRecords = new ArrayList<>();
            }
            this.openRecords.add(item);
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
         * The {@code project_checked_at} property.
         *
         * @param projectCheckedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder projectCheckedAt(OffsetDateTime projectCheckedAt) {
            this.projectCheckedAt = JsonField.ofNullable(projectCheckedAt);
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
         * The {@code token_expires_at} property.
         *
         * @param tokenExpiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenExpiresAt(OffsetDateTime tokenExpiresAt) {
            this.tokenExpiresAt = JsonField.ofNullable(tokenExpiresAt);
            return this;
        }

        /**
         * The {@code token_last4} property.
         *
         * @param tokenLast4 the value
         * @return this builder
         */
        public Builder tokenLast4(String tokenLast4) {
            this.tokenLast4 = tokenLast4;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code ArgocdConnectionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdConnectionResponse build() {
            Utils.checkRequired(openRecords, "open_records");
            Utils.checkRequired(project, "project");
            Utils.checkRequired(projectWarnings, "project_warnings");
            Utils.checkRequired(tokenLast4, "token_last4");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(url, "url");
            return new ArgocdConnectionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdConnectionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdConnectionResponse fromJson(String json) {
        return Utils.parse(json, ArgocdConnectionResponse.class);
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
