// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>Remediation</c> object.</summary>
public sealed partial record Remediation
{
    /// <summary>The <c>code_changes</c> property.</summary>
    [JsonPropertyName("code_changes")]
    public IReadOnlyList<CodeChange>? CodeChanges { get; init; }

    /// <summary>The <c>strategy</c> property.</summary>
    [JsonPropertyName("strategy")]
    public required string Strategy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Remediation? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CodeChanges, other.CodeChanges)
        && global::Hyperfluid.Equality.Equal(Strategy, other.Strategy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CodeChanges));
        hash.Add(global::Hyperfluid.Equality.Hash(Strategy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
