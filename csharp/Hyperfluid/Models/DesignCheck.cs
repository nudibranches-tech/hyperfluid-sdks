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
/// One check over the renders: "Contrast · 1 finding", or not run.
/// </summary>
public sealed partial record DesignCheck
{
    /// <summary>
    /// <c>contrast</c>, <c>keyboard</c>, <c>tokens</c>, <c>translations</c>, <c>vocabulary</c>.
    /// </summary>
    [JsonPropertyName("check")]
    public required string Check { get; init; }

    /// <summary>The <c>findings</c> property.</summary>
    [JsonPropertyName("findings")]
    public required int Findings { get; init; }

    /// <summary>
    /// The capture ran it: false while nothing was captured (shown "—").
    /// </summary>
    [JsonPropertyName("ran")]
    public required bool Ran { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DesignCheck? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Check, other.Check)
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(Ran, other.Ran)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Check));
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(Ran));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
