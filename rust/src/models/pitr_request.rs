// this file is @generated

/// Opt in to point-in-time recovery, and choose how tight it is.
///
/// PostgreSQL ships its write-ahead log to object storage one 16 MiB segment at
/// a time, and a segment is archived only when it fills or when a timer forces
/// a switch. The interval is therefore the worst-case recovery point objective
/// for an *idle* database — a busy one fills segments and ships faster on its
/// own.
#[derive(Clone, Debug, PartialEq)]
pub struct PitrRequest {
    /// Seconds between forced WAL segment switches. Absent takes the platform's
    /// recommended interval, resolved when the cluster is reconciled rather
    /// than frozen into the resource now.
    ///
    /// On a PATCH the three states differ: absent keeps whatever interval the
    /// database already pins, `null` clears that pin back to the platform's
    /// recommended interval (the resource then carries no interval at all),
    /// and a number pins it. On create, `null` and absent are the same thing.
    ///
    /// Five minutes is the recommended floor, not the enforced one: a shorter
    /// interval is a legitimate choice for a database whose writes are worth
    /// more than the segments. One minute is the hard floor, because below it
    /// the cost of near-empty segments lands on the shared object store rather
    /// than on the database that chose it.
    pub archive_interval_seconds: Option<Option<i32>>,

    /// Keep a bounded recovery point objective.
    ///
    /// `false` does not stop WAL archiving — nothing can, while a backup target
    /// is attached, because a base backup is not consistent without it. It
    /// drops the forced segment switch, so WAL ships only when a segment fills:
    /// the database stays restorable to its backups and to whatever WAL
    /// happened to fill, but an idle hour may not be recoverable. That trades
    /// a guarantee for the 16 MiB PUT a forced switch costs every interval.
    pub enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PitrRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool) -> Self {
        Self {
            archive_interval_seconds: None,
            enabled,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `archive_interval_seconds`.
    #[must_use]
    pub fn archive_interval_seconds(mut self, archive_interval_seconds: impl Into<i32>) -> Self {
        self.archive_interval_seconds = Some(Some(archive_interval_seconds.into()));
        self
    }

    /// Sends `archive_interval_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_archive_interval_seconds(mut self) -> Self {
        self.archive_interval_seconds = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PitrRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("archive_interval_seconds")?;
        let field_1 = fields.required("enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            archive_interval_seconds: field_0,
            enabled: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PitrRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "archive_interval_seconds",
            &self.archive_interval_seconds,
        )?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PitrRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PitrRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
