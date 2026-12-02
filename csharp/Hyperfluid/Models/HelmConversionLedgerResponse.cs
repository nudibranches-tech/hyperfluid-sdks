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
/// The accepted ledger. Model-written text: render it as plain text.
/// </summary>
public sealed partial record HelmConversionLedgerResponse
{
    /// <summary>The <c>entries</c> property.</summary>
    [JsonPropertyName("entries")]
    public required IReadOnlyList<HelmConversionLedgerEntry> Entries { get; init; }

    /// <summary>The <c>masked_values</c> property.</summary>
    [JsonPropertyName("masked_values")]
    public required IReadOnlyList<HelmConversionMaskedValue> MaskedValues { get; init; }

    /// <summary>The <c>secrets</c> property.</summary>
    [JsonPropertyName("secrets")]
    public required IReadOnlyList<HelmConversionLedgerSecret> Secrets { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionLedgerResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Entries, other.Entries)
        && global::Hyperfluid.Equality.Equal(MaskedValues, other.MaskedValues)
        && global::Hyperfluid.Equality.Equal(Secrets, other.Secrets)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Entries));
        hash.Add(global::Hyperfluid.Equality.Hash(MaskedValues));
        hash.Add(global::Hyperfluid.Equality.Hash(Secrets));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
