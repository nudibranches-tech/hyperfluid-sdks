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
/// Last run of a proxy's mirror warm-up.
/// </summary>
public sealed partial record MirrorRunResponse
{
    /// <summary>The <c>images_failed</c> property.</summary>
    [JsonPropertyName("images_failed")]
    public required int ImagesFailed { get; init; }

    /// <summary>The <c>images_ok</c> property.</summary>
    [JsonPropertyName("images_ok")]
    public required int ImagesOk { get; init; }

    /// <summary>
    /// First failure of the run; absent when every image synced.
    /// </summary>
    [JsonPropertyName("last_error")]
    public string? LastError { get; init; }

    /// <summary>The <c>last_run_at</c> property.</summary>
    [JsonPropertyName("last_run_at")]
    public required DateTimeOffset LastRunAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MirrorRunResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ImagesFailed, other.ImagesFailed)
        && global::Hyperfluid.Equality.Equal(ImagesOk, other.ImagesOk)
        && global::Hyperfluid.Equality.Equal(LastError, other.LastError)
        && global::Hyperfluid.Equality.Equal(LastRunAt, other.LastRunAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ImagesFailed));
        hash.Add(global::Hyperfluid.Equality.Hash(ImagesOk));
        hash.Add(global::Hyperfluid.Equality.Hash(LastError));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
