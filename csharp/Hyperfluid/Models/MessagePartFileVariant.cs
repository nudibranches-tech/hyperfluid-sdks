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
/// A file attached to the turn — today the images a user pastes or drops
/// in the composer. The BYTES stay out of the message list: opencode stores
/// them as a <c>data:</c> URL on the part, and a thread with a few screenshots
/// would re-download megabytes on every refetch during a turn. When
/// <c>embedded</c> is true they are served by
/// <c>GET …/messages/{mid}/parts/{pid}/content</c> instead.
/// </summary>
public sealed partial record MessagePartFileVariant
{
    /// <summary>
    /// True when opencode holds the bytes with the message (<c>data:</c> URL) —
    /// i.e. the part-content endpoint can serve them. False for parts that
    /// only reference a path (<c>file://</c> @-mentions from other clients).
    /// </summary>
    [JsonPropertyName("embedded")]
    public required bool Embedded { get; init; }

    /// <summary>The <c>filename</c> property.</summary>
    [JsonPropertyName("filename")]
    public string? Filename { get; init; }

    /// <summary>
    /// opencode part id (<c>prt_...</c>); also the <c>{pid}</c> of the content endpoint.
    /// </summary>
    [JsonPropertyName("id")]
    public string? Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public string Kind { get; init; } = "file";

    /// <summary>
    /// MIME type as opencode recorded it (e.g. <c>image/png</c>).
    /// </summary>
    [JsonPropertyName("mime")]
    public required string Mime { get; init; }

    /// <summary>
    /// Where the console wrote the file in the sandbox, for a file the
    /// turn's model could not read natively. Its content is then served
    /// from the sandbox while it runs.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>
    /// Decoded size in bytes, when the content is embedded.
    /// </summary>
    [JsonPropertyName("size")]
    public long? Size { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MessagePartFileVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Embedded, other.Embedded)
        && global::Hyperfluid.Equality.Equal(Filename, other.Filename)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Mime, other.Mime)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Embedded));
        hash.Add(global::Hyperfluid.Equality.Hash(Filename));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Mime));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
