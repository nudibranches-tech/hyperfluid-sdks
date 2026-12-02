// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionLedgerEntry</c> object.</summary>
public sealed partial record HelmConversionLedgerEntry
{
    /// <summary>The <c>note</c> property.</summary>
    [JsonPropertyName("note")]
    public required string Note { get; init; }

    /// <summary>
    /// <c>converted</c>, <c>approximated</c> or <c>not_converted</c>.
    /// </summary>
    [JsonPropertyName("outcome")]
    public required string Outcome { get; init; }

    /// <summary>The <c>source_kind</c> property.</summary>
    [JsonPropertyName("source_kind")]
    public required string SourceKind { get; init; }

    /// <summary>The <c>source_name</c> property.</summary>
    [JsonPropertyName("source_name")]
    public required string SourceName { get; init; }

    /// <summary>The <c>targets</c> property.</summary>
    [JsonPropertyName("targets")]
    public required IReadOnlyList<HelmConversionObjectRef> Targets { get; init; }

    /// <summary>The <c>template</c> property.</summary>
    [JsonPropertyName("template")]
    public required string Template { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionLedgerEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Note, other.Note)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(SourceKind, other.SourceKind)
        && global::Hyperfluid.Equality.Equal(SourceName, other.SourceName)
        && global::Hyperfluid.Equality.Equal(Targets, other.Targets)
        && global::Hyperfluid.Equality.Equal(Template, other.Template)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Note));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceName));
        hash.Add(global::Hyperfluid.Equality.Hash(Targets));
        hash.Add(global::Hyperfluid.Equality.Hash(Template));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
