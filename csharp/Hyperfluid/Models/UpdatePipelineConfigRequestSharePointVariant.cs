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
/// SharePoint: update the site, library, folder, Entra ID credential or
/// destination of an existing connector.
/// </summary>
public sealed partial record UpdatePipelineConfigRequestSharePointVariant
{
    /// <summary>
    /// Name of the destination bucket (must be Ready). The destination is resolved in the
    /// harbor that owns the bucket, which may differ from the pipeline's.
    /// Exactly one of <c>bucket_name</c> and <c>external_destination</c> is required.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public string? BucketName { get; init; }

    /// <summary>
    /// Optional prefix path within the destination bucket
    /// </summary>
    [JsonPropertyName("destination_prefix")]
    public string? DestinationPrefix { get; init; }

    /// <summary>The <c>external_destination</c> property.</summary>
    [JsonPropertyName("external_destination")]
    public ExternalS3Bucket? ExternalDestination { get; init; }

    /// <summary>
    /// New cron expression or <c>"one_off"</c>. Omit to leave the schedule
    /// unchanged. Must keep the pipeline's existing run cadence *kind* - a
    /// one-off connector cannot become recurring through this endpoint, and
    /// vice versa, because that also means swapping the underlying
    /// Kubernetes <c>Job</c> for a <c>CronJob</c> (or back), which the platform does
    /// not do to a live pipeline. Delete and recreate the connector to change
    /// that.
    /// </summary>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required UpdateSharePointSourceConfig Source { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "share_point";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdatePipelineConfigRequestSharePointVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(DestinationPrefix, other.DestinationPrefix)
        && global::Hyperfluid.Equality.Equal(ExternalDestination, other.ExternalDestination)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalDestination));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
