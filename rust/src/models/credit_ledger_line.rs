// this file is @generated

/// One line of the statement.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreditLedgerLine {
    /// Who authorised it. `None` for machine-written spend lines, which are
    /// attributed by principal instead.
    pub actor: Option<String>,

    pub amount_micro_credits: i64,

    /// Seconds of audio a transcription debit paid for (ADR-0075). `None` on
    /// every other line.
    pub audio_seconds: Option<i64>,

    pub balance_after_micro_credits: i64,

    pub completion_tokens: Option<i64>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Decisions a decision-model debit paid for (decision-models.md
    /// section 7). `None` on every other line.
    pub decisions: Option<i64>,

    pub id: uuid::Uuid,

    pub kind: String,

    pub model_id: Option<String>,

    pub note: Option<String>,

    pub principal_id: Option<String>,

    pub principal_type: Option<String>,

    pub prompt_tokens: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditLedgerLine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        amount_micro_credits: i64,
        balance_after_micro_credits: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kind: impl Into<String>,
    ) -> Self {
        Self {
            actor: None,
            amount_micro_credits,
            audio_seconds: None,
            balance_after_micro_credits,
            completion_tokens: None,
            created_at,
            decisions: None,
            id,
            kind: kind.into(),
            model_id: None,
            note: None,
            principal_id: None,
            principal_type: None,
            prompt_tokens: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreditLedgerLine {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("actor")?;
        let field_1 = fields.required("amount_micro_credits")?;
        let field_2 = fields.optional("audio_seconds")?;
        let field_3 = fields.required("balance_after_micro_credits")?;
        let field_4 = fields.optional("completion_tokens")?;
        let field_5 = fields.required("created_at")?;
        let field_6 = fields.optional("decisions")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.required("kind")?;
        let field_9 = fields.optional("model_id")?;
        let field_10 = fields.optional("note")?;
        let field_11 = fields.optional("principal_id")?;
        let field_12 = fields.optional("principal_type")?;
        let field_13 = fields.optional("prompt_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            amount_micro_credits: field_1,
            audio_seconds: field_2,
            balance_after_micro_credits: field_3,
            completion_tokens: field_4,
            created_at: field_5,
            decisions: field_6,
            id: field_7,
            kind: field_8,
            model_id: field_9,
            note: field_10,
            principal_id: field_11,
            principal_type: field_12,
            prompt_tokens: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreditLedgerLine {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "actor", &self.actor)?;
        out.put("amount_micro_credits", &self.amount_micro_credits)?;
        crate::models::codec::put_some(out, "audio_seconds", &self.audio_seconds)?;
        out.put(
            "balance_after_micro_credits",
            &self.balance_after_micro_credits,
        )?;
        crate::models::codec::put_some(out, "completion_tokens", &self.completion_tokens)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "decisions", &self.decisions)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "model_id", &self.model_id)?;
        crate::models::codec::put_some(out, "note", &self.note)?;
        crate::models::codec::put_some(out, "principal_id", &self.principal_id)?;
        crate::models::codec::put_some(out, "principal_type", &self.principal_type)?;
        crate::models::codec::put_some(out, "prompt_tokens", &self.prompt_tokens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreditLedgerLine {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreditLedgerLine {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
