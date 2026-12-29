// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArchiveExportRequest</c> object.</summary>
public sealed partial record ArchiveExportRequest
{
    /// <summary>
    /// Staging bucket the exported archive is written to (same Harbor).
    /// Absent: the environment's transit space.
    /// </summary>
    [JsonPropertyName("destination_bucket_name")]
    public string? DestinationBucketName { get; init; }

    /// <summary>
    /// Defaults to <c>&lt;bucket_name&gt;.zip</c>.
    /// </summary>
    [JsonPropertyName("destination_file_name")]
    public string? DestinationFileName { get; init; }

    /// <summary>
    /// Path within an explicit staging bucket. Refused with transit.
    /// </summary>
    [JsonPropertyName("destination_file_path")]
    public string? DestinationFilePath { get; init; }

    /// <summary>
    /// Prefix filtering which objects are included in the archive.
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>The <c>selection</c> property.</summary>
    [JsonPropertyName("selection")]
    public ArchiveSelection? Selection { get; init; }

    /// <summary>
    /// Whether to strip the prefix from paths inside the archive.
    /// </summary>
    [JsonPropertyName("strip_prefix")]
    public bool? StripPrefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchiveExportRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DestinationBucketName, other.DestinationBucketName)
        && global::Hyperfluid.Equality.Equal(DestinationFileName, other.DestinationFileName)
        && global::Hyperfluid.Equality.Equal(DestinationFilePath, other.DestinationFilePath)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(Selection, other.Selection)
        && global::Hyperfluid.Equality.Equal(StripPrefix, other.StripPrefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationBucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationFileName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationFilePath));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Selection));
        hash.Add(global::Hyperfluid.Equality.Hash(StripPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
