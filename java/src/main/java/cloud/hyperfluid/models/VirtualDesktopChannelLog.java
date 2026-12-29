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
import java.util.UUID;

/**
 * Audit payload for one channel fact of a Bluewarp session, copied from the host's event log by the
 * console's poller. The actor is the session's owner. Never content: the host does not send any.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopChannelLog {
    @JsonProperty("bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytes = JsonField.missing();

    @JsonProperty("bytes_read")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesRead = JsonField.missing();

    @JsonProperty("bytes_written")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesWritten = JsonField.missing();

    @JsonProperty("dir")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> dir = JsonField.missing();

    @JsonProperty("directories")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> directories = JsonField.missing();

    @JsonProperty("directory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> directory = JsonField.missing();

    @JsonProperty("event_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> eventId = JsonField.missing();

    @JsonProperty("family")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> family = JsonField.missing();

    @JsonProperty("files")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> files = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("host_time")
    private OffsetDateTime hostTime;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("names")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> names = JsonField.missing();

    @JsonProperty("names_omitted")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> namesOmitted = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("read_only")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> readOnly = JsonField.missing();

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("result")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> result = JsonField.missing();

    @JsonProperty("session_id")
    private UUID sessionId;

    @JsonProperty("sha256")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sha256 = JsonField.missing();

    @JsonProperty("virtual_machine_id")
    private UUID virtualMachineId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopChannelLog() {}

    private VirtualDesktopChannelLog(Builder builder) {
        this.bytes = builder.bytes;
        this.bytesRead = builder.bytesRead;
        this.bytesWritten = builder.bytesWritten;
        this.dir = builder.dir;
        this.directories = builder.directories;
        this.directory = builder.directory;
        this.eventId = builder.eventId;
        this.family = builder.family;
        this.files = builder.files;
        this.harborId = builder.harborId;
        this.hostTime = builder.hostTime;
        this.kind = builder.kind;
        this.name = builder.name;
        this.names = builder.names.map(Utils::copyList);
        this.namesOmitted = builder.namesOmitted;
        this.path = builder.path;
        this.readOnly = builder.readOnly;
        this.resourceId = builder.resourceId;
        this.result = builder.result;
        this.sessionId = builder.sessionId;
        this.sha256 = builder.sha256;
        this.virtualMachineId = builder.virtualMachineId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopChannelLog}.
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
        builder.bytes = bytes;
        builder.bytesRead = bytesRead;
        builder.bytesWritten = bytesWritten;
        builder.dir = dir;
        builder.directories = directories;
        builder.directory = directory;
        builder.eventId = eventId;
        builder.family = family;
        builder.files = files;
        builder.harborId = harborId;
        builder.hostTime = hostTime;
        builder.kind = kind;
        builder.name = name;
        builder.names = names.map(Utils::mutableList);
        builder.namesOmitted = namesOmitted;
        builder.path = path;
        builder.readOnly = readOnly;
        builder.resourceId = resourceId;
        builder.result = result;
        builder.sessionId = sessionId;
        builder.sha256 = sha256;
        builder.virtualMachineId = virtualMachineId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Bytes transferred (clipboard, file).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytes() {
        return bytes.asOptional();
    }

    /**
     * The {@code bytes_read} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesRead() {
        return bytesRead.asOptional();
    }

    /**
     * The {@code bytes_written} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesWritten() {
        return bytesWritten.asOptional();
    }

    /**
     * <code>to_host</code> or <code>from_host</code> (transfers, sound; the microphone is <code>
     * audio.start</code> / <code>audio.stop</code> with <code>to_host</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> dir() {
        return dir.asOptional();
    }

    /**
     * How many directories they are in, when more than one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> directories() {
        return directories.asOptional();
    }

    /**
     * A directory, relative to the shared folder: a <code>drive.io</code> that sums several files
     * closed in or under it (same bounds as <code>name</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> directory() {
        return directory.asOptional();
    }

    /**
     * UUIDv5 of the fact's place in the host's log (VM uid, host boot, <code>seq</code>): the same
     * fact read twice (a retried poll, a console that stopped before it saved its cursor) carries
     * the same id, which the audit pipeline publishes as the record id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> eventId() {
        return eventId.asOptional();
    }

    /**
     * The channel family a <code>channel.violation</code> names (<code>clipboard</code>, <code>file
     * </code>, <code>audio</code>, <code>drive</code>…).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> family() {
        return family.asOptional();
    }

    /**
     * How many files such a <code>drive.io</code> sums, exactly.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> files() {
        return files.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The host's clock when it recorded the fact.
     *
     * @return the value, never null
     */
    public OffsetDateTime hostTime() {
        return Utils.required(hostTime, "host_time");
    }

    /**
     * The host's event kind.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * A transferred file's name, or a shared folder's name (at most 512 bytes; control, bidi and
     * invisible characters removed).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The names of the files in <code>directory</code>: at most 64, 2 KiB together, each cleaned
     * like <code>name</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> names() {
        return names.asOptional();
    }

    /**
     * How many files of <code>directory</code> are not in <code>names</code>, when some are not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> namesOmitted() {
        return namesOmitted.asOptional();
    }

    /**
     * The path of one file, relative to the shared folder (<code>drive.io</code> of a single file;
     * same bounds). Never a directory: see <code>directory</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The shared folder is mounted read-only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> readOnly() {
        return readOnly.asOptional();
    }

    /**
     * <code>&lt;harbor slug&gt;/&lt;virtual machine id&gt;</code>, so the audit-log API's <code>
     * resource_id</code> filter reaches the desktop's channel facts.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The outcome of a transfer (<code>stored</code>, <code>complete</code>, <code>
     * refused:too_large</code>…), or what a <code>channel.violation</code> broke.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> result() {
        return result.asOptional();
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public UUID sessionId() {
        return Utils.required(sessionId, "session_id");
    }

    /**
     * Lowercase hex SHA-256 of what was transferred (clipboard, file transfer). The host computes
     * none for the shared folder (<code>drive.io</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sha256() {
        return sha256.asOptional();
    }

    /**
     * The {@code virtual_machine_id} property.
     *
     * @return the value, never null
     */
    public UUID virtualMachineId() {
        return Utils.required(virtualMachineId, "virtual_machine_id");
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
        VirtualDesktopChannelLog that = (VirtualDesktopChannelLog) o;
        return Objects.equals(bytes, that.bytes)
                && Objects.equals(bytesRead, that.bytesRead)
                && Objects.equals(bytesWritten, that.bytesWritten)
                && Objects.equals(dir, that.dir)
                && Objects.equals(directories, that.directories)
                && Objects.equals(directory, that.directory)
                && Objects.equals(eventId, that.eventId)
                && Objects.equals(family, that.family)
                && Objects.equals(files, that.files)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(hostTime, that.hostTime)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(names, that.names)
                && Objects.equals(namesOmitted, that.namesOmitted)
                && Objects.equals(path, that.path)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(result, that.result)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(sha256, that.sha256)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bytes,
                bytesRead,
                bytesWritten,
                dir,
                directories,
                directory,
                eventId,
                family,
                files,
                harborId,
                hostTime,
                kind,
                name,
                names,
                namesOmitted,
                path,
                readOnly,
                resourceId,
                result,
                sessionId,
                sha256,
                virtualMachineId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopChannelLog{"
                + "bytes="
                + bytes
                + ", bytesRead="
                + bytesRead
                + ", bytesWritten="
                + bytesWritten
                + ", dir="
                + dir
                + ", directories="
                + directories
                + ", directory="
                + directory
                + ", eventId="
                + eventId
                + ", family="
                + family
                + ", files="
                + files
                + ", harborId="
                + harborId
                + ", hostTime="
                + hostTime
                + ", kind="
                + kind
                + ", name="
                + name
                + ", names="
                + names
                + ", namesOmitted="
                + namesOmitted
                + ", path="
                + path
                + ", readOnly="
                + readOnly
                + ", resourceId="
                + resourceId
                + ", result="
                + result
                + ", sessionId="
                + sessionId
                + ", sha256="
                + sha256
                + ", virtualMachineId="
                + virtualMachineId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopChannelLog}. */
    public static final class Builder {
        private JsonField<Long> bytes = JsonField.missing();
        private JsonField<Long> bytesRead = JsonField.missing();
        private JsonField<Long> bytesWritten = JsonField.missing();
        private JsonField<String> dir = JsonField.missing();
        private JsonField<Long> directories = JsonField.missing();
        private JsonField<String> directory = JsonField.missing();
        private JsonField<UUID> eventId = JsonField.missing();
        private JsonField<String> family = JsonField.missing();
        private JsonField<Long> files = JsonField.missing();
        private UUID harborId;
        private OffsetDateTime hostTime;
        private String kind;
        private JsonField<String> name = JsonField.missing();
        private JsonField<List<String>> names = JsonField.missing();
        private JsonField<Long> namesOmitted = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private JsonField<Boolean> readOnly = JsonField.missing();
        private String resourceId;
        private JsonField<String> result = JsonField.missing();
        private UUID sessionId;
        private JsonField<String> sha256 = JsonField.missing();
        private UUID virtualMachineId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Bytes transferred (clipboard, file).
         *
         * @param bytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytes(Long bytes) {
            this.bytes = JsonField.ofNullable(bytes);
            return this;
        }

        /**
         * The {@code bytes_read} property.
         *
         * @param bytesRead the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesRead(Long bytesRead) {
            this.bytesRead = JsonField.ofNullable(bytesRead);
            return this;
        }

        /**
         * The {@code bytes_written} property.
         *
         * @param bytesWritten the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesWritten(Long bytesWritten) {
            this.bytesWritten = JsonField.ofNullable(bytesWritten);
            return this;
        }

        /**
         * <code>to_host</code> or <code>from_host</code> (transfers, sound; the microphone is
         * <code>audio.start</code> / <code>audio.stop</code> with <code>to_host</code>).
         *
         * @param dir the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dir(String dir) {
            this.dir = JsonField.ofNullable(dir);
            return this;
        }

        /**
         * How many directories they are in, when more than one.
         *
         * @param directories the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder directories(Long directories) {
            this.directories = JsonField.ofNullable(directories);
            return this;
        }

        /**
         * A directory, relative to the shared folder: a <code>drive.io</code> that sums several
         * files closed in or under it (same bounds as <code>name</code>).
         *
         * @param directory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder directory(String directory) {
            this.directory = JsonField.ofNullable(directory);
            return this;
        }

        /**
         * UUIDv5 of the fact's place in the host's log (VM uid, host boot, <code>seq</code>): the
         * same fact read twice (a retried poll, a console that stopped before it saved its cursor)
         * carries the same id, which the audit pipeline publishes as the record id.
         *
         * @param eventId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eventId(UUID eventId) {
            this.eventId = JsonField.ofNullable(eventId);
            return this;
        }

        /**
         * The channel family a <code>channel.violation</code> names (<code>clipboard</code>, <code>
         * file</code>, <code>audio</code>, <code>drive</code>…).
         *
         * @param family the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder family(String family) {
            this.family = JsonField.ofNullable(family);
            return this;
        }

        /**
         * How many files such a <code>drive.io</code> sums, exactly.
         *
         * @param files the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder files(Long files) {
            this.files = JsonField.ofNullable(files);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The host's clock when it recorded the fact.
         *
         * @param hostTime the value
         * @return this builder
         */
        public Builder hostTime(OffsetDateTime hostTime) {
            this.hostTime = hostTime;
            return this;
        }

        /**
         * The host's event kind.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * A transferred file's name, or a shared folder's name (at most 512 bytes; control, bidi
         * and invisible characters removed).
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The names of the files in <code>directory</code>: at most 64, 2 KiB together, each
         * cleaned like <code>name</code>.
         *
         * @param names the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder names(List<String> names) {
            this.names = JsonField.ofNullable(Utils.mutableList(names));
            return this;
        }

        /**
         * Adds an item to {@code names}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNamesItem(String item) {
            List<String> items = this.names.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.names = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * How many files of <code>directory</code> are not in <code>names</code>, when some are
         * not.
         *
         * @param namesOmitted the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder namesOmitted(Long namesOmitted) {
            this.namesOmitted = JsonField.ofNullable(namesOmitted);
            return this;
        }

        /**
         * The path of one file, relative to the shared folder (<code>drive.io</code> of a single
         * file; same bounds). Never a directory: see <code>directory</code>.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * The shared folder is mounted read-only.
         *
         * @param readOnly the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = JsonField.ofNullable(readOnly);
            return this;
        }

        /**
         * <code>&lt;harbor slug&gt;/&lt;virtual machine id&gt;</code>, so the audit-log API's
         * <code>resource_id</code> filter reaches the desktop's channel facts.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The outcome of a transfer (<code>stored</code>, <code>complete</code>, <code>
         * refused:too_large</code>…), or what a <code>channel.violation</code> broke.
         *
         * @param result the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder result(String result) {
            this.result = JsonField.ofNullable(result);
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * Lowercase hex SHA-256 of what was transferred (clipboard, file transfer). The host
         * computes none for the shared folder (<code>drive.io</code>).
         *
         * @param sha256 the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sha256(String sha256) {
            this.sha256 = JsonField.ofNullable(sha256);
            return this;
        }

        /**
         * The {@code virtual_machine_id} property.
         *
         * @param virtualMachineId the value
         * @return this builder
         */
        public Builder virtualMachineId(UUID virtualMachineId) {
            this.virtualMachineId = virtualMachineId;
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
         * The {@code VirtualDesktopChannelLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopChannelLog build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(hostTime, "host_time");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(virtualMachineId, "virtual_machine_id");
            return new VirtualDesktopChannelLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopChannelLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopChannelLog fromJson(String json) {
        return Utils.parse(json, VirtualDesktopChannelLog.class);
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
