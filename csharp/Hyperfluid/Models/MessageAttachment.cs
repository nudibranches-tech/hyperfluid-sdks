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
/// One image attached to a user turn. The BFF re-encodes it as the <c>data:</c>
/// URL <c>file</c> part opencode expects — verified on opencode 1.18.18: a
/// <c>{ type: "file", mime, filename, url: "data:&lt;mime&gt;;base64,…" }</c> part is
/// accepted on <c>/session/{id}/message</c>, stored verbatim in the message list,
/// and handed to the model as an image.
/// </summary>
public sealed partial record MessageAttachment
{
    /// <summary>
    /// Raw bytes, standard base64 (NO <c>data:</c> prefix). Decoded size ≤ 5 MiB.
    /// </summary>
    [JsonPropertyName("data")]
    public required string Data { get; init; }

    /// <summary>
    /// Original file name, shown in the transcript. Sanitized before forwarding.
    /// </summary>
    [JsonPropertyName("filename")]
    public string? Filename { get; init; }

    /// <summary>
    /// Image MIME type; one of <c>image/png</c>, <c>image/jpeg</c>, <c>image/gif</c>,
    /// <c>image/webp</c>.
    /// </summary>
    [JsonPropertyName("mime")]
    public required string Mime { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MessageAttachment? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Data, other.Data)
        && global::Hyperfluid.Equality.Equal(Filename, other.Filename)
        && global::Hyperfluid.Equality.Equal(Mime, other.Mime)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Data));
        hash.Add(global::Hyperfluid.Equality.Hash(Filename));
        hash.Add(global::Hyperfluid.Equality.Hash(Mime));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
