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
/// Create a SharePoint connector: copy files from a SharePoint document library
/// into an S3 bucket, optionally extracting their text into an Iceberg table.
/// </summary>
/// <remarks>
/// The extraction block is [<c>GDriveExtractionConfig</c>], reused rather than
/// copied. Nothing in it is specific to Google Drive — it is "the extraction
/// step a file connector appends", with the same two variants and the same OCR
/// configuration — and the name lags for the reason [<c>api_key::ApiKey</c>]'s does:
/// renaming it would churn the OpenAPI schema, the generated console client and
/// the CLI's progenitor types for no behavioural gain.
/// </remarks>
public sealed partial record CreateSharePointPipelineRequest
{
    /// <summary>
    /// HFBucket CRD name (must be Ready). Exactly one of <c>bucket_name</c> and
    /// <c>external_destination</c> is required.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public string? BucketName { get; init; }

    /// <summary>The <c>decision</c> property.</summary>
    [JsonPropertyName("decision")]
    public DecideStepConfig? Decision { get; init; }

    /// <summary>
    /// Optional prefix path within the destination bucket
    /// </summary>
    [JsonPropertyName("destination_prefix")]
    public string? DestinationPrefix { get; init; }

    /// <summary>The <c>external_destination</c> property.</summary>
    [JsonPropertyName("external_destination")]
    public ExternalS3Bucket? ExternalDestination { get; init; }

    /// <summary>The <c>extraction</c> property.</summary>
    [JsonPropertyName("extraction")]
    public GDriveExtractionConfig? Extraction { get; init; }

    /// <summary>
    /// Harbor UUID that owns the destination bucket
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>pipeline</c> property.</summary>
    [JsonPropertyName("pipeline")]
    public required PipelineMetadata Pipeline { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required SharePointSourceConfig Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateSharePointPipelineRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(Decision, other.Decision)
        && global::Hyperfluid.Equality.Equal(DestinationPrefix, other.DestinationPrefix)
        && global::Hyperfluid.Equality.Equal(ExternalDestination, other.ExternalDestination)
        && global::Hyperfluid.Equality.Equal(Extraction, other.Extraction)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Pipeline, other.Pipeline)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(Decision));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalDestination));
        hash.Add(global::Hyperfluid.Equality.Hash(Extraction));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipeline));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
