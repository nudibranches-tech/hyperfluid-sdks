// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BackupTargetVolumePointsResponse</c> object.</summary>
public sealed partial record BackupTargetVolumePointsResponse
{
    /// <summary>
    /// Completed volume restore points kept on this target, of every app and workstation of the
    /// environment. Deleting the target makes them unrestorable from Hyperfluid; they stay in the
    /// bucket.
    /// </summary>
    [JsonPropertyName("restorable_points")]
    public required int RestorablePoints { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BackupTargetVolumePointsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(RestorablePoints, other.RestorablePoints)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(RestorablePoints));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
