// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A user asked for an agent's Matrix bot to log in again (ADR-0058 §6): the
/// operator then mounts the bot's password and recovery key in its channel
/// gateway for a bounded time. Written after every accepted request, best-effort
/// like the audit rows that follow a write already made (a failed write is
/// logged, the request is not undone). Names the agent and the secrets, never a
/// value.
/// </summary>
public sealed partial record AuditLogEventAiAgentMatrixReloginRequestedVariant
{
    /// <summary>The <c>data</c> property.</summary>
    [JsonPropertyName("data")]
    public required AiAgentMatrixReloginRequestedLog Data { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "ai_agent_matrix_relogin_requested";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuditLogEventAiAgentMatrixReloginRequestedVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Data, other.Data)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Data));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
