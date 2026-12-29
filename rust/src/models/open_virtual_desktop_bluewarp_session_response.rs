// this file is @generated
use super::{
    bluewarp_grant::BluewarpGrant, bluewarp_output::BluewarpOutput,
    channels_summary::ChannelsSummary,
};

/// What a browser needs to open a Bluewarp session (build contract 1.9). No
/// username, no password: the token is bound to the client's key and verified
/// by the host. Sent with `Cache-Control: no-store`; its `Debug` never prints
/// the token, the ticket or the relay URL (which carries the ticket).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OpenVirtualDesktopBluewarpSessionResponse {
    pub channels: ChannelsSummary,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub grants: Vec<BluewarpGrant>,

    /// The certificate hashes the browser pins (lowercase hex).
    pub host_certificate_hashes: Vec<String>,

    /// Lowercase hex SHA-256 of the host identity certificate (the token's
    /// `hid`).
    pub host_identity_sha256: String,

    /// Renew before this many seconds pass, or the host ends the session.
    pub lease_seconds: i64,

    pub output: BluewarpOutput,

    /// `https://<ticket>.<relay public host>:<port>/bw`.
    pub relay_url: String,

    /// The session's hard end (the token's `send`).
    pub session_expires_at: chrono::DateTime<chrono::Utc>,

    pub session_id: uuid::Uuid,

    /// The single-use relay ticket (26 characters).
    pub ticket: String,

    /// The `use: open` session token (compact JWS), valid until `expires_at`.
    pub token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenVirtualDesktopBluewarpSessionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        channels: ChannelsSummary,
        expires_at: chrono::DateTime<chrono::Utc>,
        grants: Vec<BluewarpGrant>,
        host_certificate_hashes: Vec<String>,
        host_identity_sha256: impl Into<String>,
        lease_seconds: i64,
        output: BluewarpOutput,
        relay_url: impl Into<String>,
        session_expires_at: chrono::DateTime<chrono::Utc>,
        session_id: uuid::Uuid,
        ticket: impl Into<String>,
        token: impl Into<String>,
    ) -> Self {
        Self {
            channels,
            expires_at,
            grants,
            host_certificate_hashes,
            host_identity_sha256: host_identity_sha256.into(),
            lease_seconds,
            output,
            relay_url: relay_url.into(),
            session_expires_at,
            session_id,
            ticket: ticket.into(),
            token: token.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpenVirtualDesktopBluewarpSessionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("channels")?;
        let field_1 = fields.required("expires_at")?;
        let field_2 = fields.required("grants")?;
        let field_3 = fields.required("host_certificate_hashes")?;
        let field_4 = fields.required("host_identity_sha256")?;
        let field_5 = fields.required("lease_seconds")?;
        let field_6 = fields.required("output")?;
        let field_7 = fields.required("relay_url")?;
        let field_8 = fields.required("session_expires_at")?;
        let field_9 = fields.required("session_id")?;
        let field_10 = fields.required("ticket")?;
        let field_11 = fields.required("token")?;
        let rest = fields.rest()?;
        Ok(Self {
            channels: field_0,
            expires_at: field_1,
            grants: field_2,
            host_certificate_hashes: field_3,
            host_identity_sha256: field_4,
            lease_seconds: field_5,
            output: field_6,
            relay_url: field_7,
            session_expires_at: field_8,
            session_id: field_9,
            ticket: field_10,
            token: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpenVirtualDesktopBluewarpSessionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("channels", &self.channels)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("grants", &self.grants)?;
        out.put("host_certificate_hashes", &self.host_certificate_hashes)?;
        out.put("host_identity_sha256", &self.host_identity_sha256)?;
        out.put("lease_seconds", &self.lease_seconds)?;
        out.put("output", &self.output)?;
        out.put("relay_url", &self.relay_url)?;
        out.put("session_expires_at", &self.session_expires_at)?;
        out.put("session_id", &self.session_id)?;
        out.put("ticket", &self.ticket)?;
        out.put("token", &self.token)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpenVirtualDesktopBluewarpSessionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpenVirtualDesktopBluewarpSessionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
