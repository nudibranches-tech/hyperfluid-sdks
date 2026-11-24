// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the volume's holder owns the claim (<c>Claimed</c>) or is giving it up
/// (<c>Releasing</c>). The operator's open enum folds an unknown state into
/// <c>Releasing</c>: held, nothing granted, nothing rendered.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HfVolumeAttachmentState>))]
public readonly partial record struct HfVolumeAttachmentState(string Value) : IStringEnum<HfVolumeAttachmentState>
{
    /// <summary><c>Claimed</c></summary>
    public static HfVolumeAttachmentState Claimed { get; } = new("Claimed");

    /// <summary><c>Releasing</c></summary>
    public static HfVolumeAttachmentState Releasing { get; } = new("Releasing");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Claimed" or "Releasing";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Claimed</c></summary>
        public const string Claimed = "Claimed";

        /// <summary><c>Releasing</c></summary>
        public const string Releasing = "Releasing";
    }

    static HfVolumeAttachmentState IStringEnum<HfVolumeAttachmentState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HfVolumeAttachmentState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
