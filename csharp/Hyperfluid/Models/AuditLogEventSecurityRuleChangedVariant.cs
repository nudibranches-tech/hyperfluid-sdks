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
/// A member changed one of the organization's own security rules from the console (the
/// retention of deferred inference, ADR-0100). Written after the change, best-effort like
/// the other rows that follow a write already made. The actor is the request's <c>oauth_id</c>.
/// </summary>
public sealed partial record AuditLogEventSecurityRuleChangedVariant
{
    /// <summary>The <c>data</c> property.</summary>
    [JsonPropertyName("data")]
    public required SecurityRuleChangedLog Data { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "security_rule_changed";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuditLogEventSecurityRuleChangedVariant? other) =>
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
