// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateCatalogExposureRequestBody</c> object.</summary>
public sealed partial record UpdateCatalogExposureRequestBody
{
    /// <summary>The <c>exposure_mode</c> property.</summary>
    [JsonPropertyName("exposure_mode")]
    public required ExposureMode ExposureMode { get; init; }

    /// <summary>
    /// Allowlist applied when <c>exposure_mode</c> is <c>selected</c>; ignored (and
    /// cleared) when <c>all</c>.
    /// </summary>
    [JsonPropertyName("tables")]
    public IReadOnlyList<ExposedTableRef>? Tables { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateCatalogExposureRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExposureMode, other.ExposureMode)
        && global::Hyperfluid.Equality.Equal(Tables, other.Tables)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExposureMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Tables));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
