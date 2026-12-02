// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ContainerAppArgocdState>))]
public readonly partial record struct ContainerAppArgocdState(string Value) : IStringEnum<ContainerAppArgocdState>
{
    /// <summary><c>not_tracked</c></summary>
    public static ContainerAppArgocdState NotTracked { get; } = new("not_tracked");

    /// <summary><c>tracked</c></summary>
    public static ContainerAppArgocdState Tracked { get; } = new("tracked");

    /// <summary><c>unresolved</c></summary>
    public static ContainerAppArgocdState Unresolved { get; } = new("unresolved");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "not_tracked" or "tracked" or "unresolved";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_tracked</c></summary>
        public const string NotTracked = "not_tracked";

        /// <summary><c>tracked</c></summary>
        public const string Tracked = "tracked";

        /// <summary><c>unresolved</c></summary>
        public const string Unresolved = "unresolved";
    }

    static ContainerAppArgocdState IStringEnum<ContainerAppArgocdState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ContainerAppArgocdState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
