// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RenewAccessRequestBody</c> object.</summary>
public sealed partial record RenewAccessRequestBody
{
    /// <summary>
    /// Hours the access lasts from the moment the renewal is applied, 1 to 720.
    /// </summary>
    [JsonPropertyName("duration_hours")]
    public required int DurationHours { get; init; }

    /// <summary>
    /// Why the access is still needed, 1 to 2000 characters. Shown to the
    /// approvers in the console; never copied into an email or the audit log.
    /// </summary>
    [JsonPropertyName("justification")]
    public required string Justification { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RenewAccessRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DurationHours, other.DurationHours)
        && global::Hyperfluid.Equality.Equal(Justification, other.Justification)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DurationHours));
        hash.Add(global::Hyperfluid.Equality.Hash(Justification));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
