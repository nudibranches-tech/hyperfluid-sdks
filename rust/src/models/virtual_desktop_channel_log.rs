// this file is @generated

/// Audit payload for one channel fact of a Bluewarp session, copied from the host's event log by the console's poller. The actor
/// is the session's owner. Never content: the host does not send any.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopChannelLog {
    /// Bytes transferred (clipboard, file).
    pub bytes: Option<i64>,

    pub bytes_read: Option<i64>,

    pub bytes_written: Option<i64>,

    /// `to_host` or `from_host` (transfers, sound; the microphone is
    /// `audio.start` / `audio.stop` with `to_host`).
    pub dir: Option<String>,

    /// How many directories they are in, when more than one.
    pub directories: Option<i64>,

    /// A directory, relative to the shared folder: a `drive.io` that sums
    /// several files closed in or under it (same bounds as `name`).
    pub directory: Option<String>,

    /// UUIDv5 of the fact's place in the host's log (VM uid, host boot,
    /// `seq`): the same fact read twice (a retried poll, a console that
    /// stopped before it saved its cursor) carries the same id, which the
    /// audit pipeline publishes as the record id.
    pub event_id: Option<uuid::Uuid>,

    /// The channel family a `channel.violation` names (`clipboard`, `file`,
    /// `audio`, `drive`…).
    pub family: Option<String>,

    /// How many files such a `drive.io` sums, exactly.
    pub files: Option<i64>,

    pub harbor_id: uuid::Uuid,

    /// The host's clock when it recorded the fact.
    pub host_time: chrono::DateTime<chrono::Utc>,

    /// The host's event kind.
    pub kind: String,

    /// A transferred file's name, or a shared folder's name (at most 512
    /// bytes; control, bidi and invisible characters removed).
    pub name: Option<String>,

    /// The names of the files in `directory`: at most 64, 2 KiB together, each
    /// cleaned like `name`.
    pub names: Option<Vec<String>>,

    /// How many files of `directory` are not in `names`, when some are not.
    pub names_omitted: Option<i64>,

    /// The path of one file, relative to the shared folder (`drive.io` of a
    /// single file; same bounds). Never a directory: see `directory`.
    pub path: Option<String>,

    /// The shared folder is mounted read-only.
    pub read_only: Option<bool>,

    /// `<harbor slug>/<virtual machine id>`, so the audit-log API's
    /// `resource_id` filter reaches the desktop's channel facts.
    pub resource_id: String,

    /// The outcome of a transfer (`stored`, `complete`, `refused:too_large`…),
    /// or what a `channel.violation` broke.
    pub result: Option<String>,

    pub session_id: uuid::Uuid,

    /// Lowercase hex SHA-256 of what was transferred (clipboard, file
    /// transfer). The host computes none for the shared folder (`drive.io`).
    pub sha256: Option<String>,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopChannelLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        host_time: chrono::DateTime<chrono::Utc>,
        kind: impl Into<String>,
        resource_id: impl Into<String>,
        session_id: uuid::Uuid,
        virtual_machine_id: uuid::Uuid,
    ) -> Self {
        Self {
            bytes: None,
            bytes_read: None,
            bytes_written: None,
            dir: None,
            directories: None,
            directory: None,
            event_id: None,
            family: None,
            files: None,
            harbor_id,
            host_time,
            kind: kind.into(),
            name: None,
            names: None,
            names_omitted: None,
            path: None,
            read_only: None,
            resource_id: resource_id.into(),
            result: None,
            session_id,
            sha256: None,
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopChannelLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bytes")?;
        let field_1 = fields.optional("bytes_read")?;
        let field_2 = fields.optional("bytes_written")?;
        let field_3 = fields.optional("dir")?;
        let field_4 = fields.optional("directories")?;
        let field_5 = fields.optional("directory")?;
        let field_6 = fields.optional("event_id")?;
        let field_7 = fields.optional("family")?;
        let field_8 = fields.optional("files")?;
        let field_9 = fields.required("harbor_id")?;
        let field_10 = fields.required("host_time")?;
        let field_11 = fields.required("kind")?;
        let field_12 = fields.optional("name")?;
        let field_13 = fields.optional("names")?;
        let field_14 = fields.optional("names_omitted")?;
        let field_15 = fields.optional("path")?;
        let field_16 = fields.optional("read_only")?;
        let field_17 = fields.required("resource_id")?;
        let field_18 = fields.optional("result")?;
        let field_19 = fields.required("session_id")?;
        let field_20 = fields.optional("sha256")?;
        let field_21 = fields.required("virtual_machine_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes: field_0,
            bytes_read: field_1,
            bytes_written: field_2,
            dir: field_3,
            directories: field_4,
            directory: field_5,
            event_id: field_6,
            family: field_7,
            files: field_8,
            harbor_id: field_9,
            host_time: field_10,
            kind: field_11,
            name: field_12,
            names: field_13,
            names_omitted: field_14,
            path: field_15,
            read_only: field_16,
            resource_id: field_17,
            result: field_18,
            session_id: field_19,
            sha256: field_20,
            virtual_machine_id: field_21,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopChannelLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bytes", &self.bytes)?;
        crate::models::codec::put_some(out, "bytes_read", &self.bytes_read)?;
        crate::models::codec::put_some(out, "bytes_written", &self.bytes_written)?;
        crate::models::codec::put_some(out, "dir", &self.dir)?;
        crate::models::codec::put_some(out, "directories", &self.directories)?;
        crate::models::codec::put_some(out, "directory", &self.directory)?;
        crate::models::codec::put_some(out, "event_id", &self.event_id)?;
        crate::models::codec::put_some(out, "family", &self.family)?;
        crate::models::codec::put_some(out, "files", &self.files)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("host_time", &self.host_time)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "names", &self.names)?;
        crate::models::codec::put_some(out, "names_omitted", &self.names_omitted)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        crate::models::codec::put_some(out, "read_only", &self.read_only)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "result", &self.result)?;
        out.put("session_id", &self.session_id)?;
        crate::models::codec::put_some(out, "sha256", &self.sha256)?;
        out.put("virtual_machine_id", &self.virtual_machine_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopChannelLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopChannelLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
