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
/// What the Preview's app answers about being framed: the page frames it unless these refuse.
/// </summary>
public sealed partial record PreviewFrameView
{
    /// <summary>The <c>checked_at</c> property.</summary>
    [JsonPropertyName("checked_at")]
    public required DateTimeOffset CheckedAt { get; init; }

    /// <summary>
    /// Why it could not be asked.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// The <c>frame-ancestors</c> directive of its <c>Content-Security-Policy</c>, as sent.
    /// </summary>
    [JsonPropertyName("frame_ancestors")]
    public string? FrameAncestors { get; init; }

    /// <summary>
    /// The status <c>GET /</c> answered with; absent when it was not asked or not reached.
    /// </summary>
    [JsonPropertyName("status")]
    public int? Status { get; init; }

    /// <summary>
    /// The Preview's address, when it runs.
    /// </summary>
    [JsonPropertyName("url")]
    public string? Url { get; init; }

    /// <summary>
    /// The <c>X-Frame-Options</c> header, as sent.
    /// </summary>
    [JsonPropertyName("x_frame_options")]
    public string? XFrameOptions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PreviewFrameView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CheckedAt, other.CheckedAt)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(FrameAncestors, other.FrameAncestors)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(XFrameOptions, other.XFrameOptions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CheckedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(FrameAncestors));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(XFrameOptions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
