// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A font of the allow-list (Google Fonts, sans-serif UI faces). Absent means the system stack.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StyleFont>))]
public readonly partial record struct StyleFont(string Value) : IStringEnum<StyleFont>
{
    /// <summary><c>Inter</c></summary>
    public static StyleFont Inter { get; } = new("Inter");

    /// <summary><c>Source Sans 3</c></summary>
    public static StyleFont SourceSans3 { get; } = new("Source Sans 3");

    /// <summary><c>Roboto</c></summary>
    public static StyleFont Roboto { get; } = new("Roboto");

    /// <summary><c>Open Sans</c></summary>
    public static StyleFont OpenSans { get; } = new("Open Sans");

    /// <summary><c>Lato</c></summary>
    public static StyleFont Lato { get; } = new("Lato");

    /// <summary><c>Noto Sans</c></summary>
    public static StyleFont NotoSans { get; } = new("Noto Sans");

    /// <summary><c>IBM Plex Sans</c></summary>
    public static StyleFont IbmPlexSans { get; } = new("IBM Plex Sans");

    /// <summary><c>Work Sans</c></summary>
    public static StyleFont WorkSans { get; } = new("Work Sans");

    /// <summary><c>Nunito Sans</c></summary>
    public static StyleFont NunitoSans { get; } = new("Nunito Sans");

    /// <summary><c>Public Sans</c></summary>
    public static StyleFont PublicSans { get; } = new("Public Sans");

    /// <summary><c>Atkinson Hyperlegible</c></summary>
    public static StyleFont AtkinsonHyperlegible { get; } = new("Atkinson Hyperlegible");

    /// <summary><c>Fira Sans</c></summary>
    public static StyleFont FiraSans { get; } = new("Fira Sans");

    /// <summary><c>Lexend</c></summary>
    public static StyleFont Lexend { get; } = new("Lexend");

    /// <summary><c>Montserrat</c></summary>
    public static StyleFont Montserrat { get; } = new("Montserrat");

    /// <summary><c>Poppins</c></summary>
    public static StyleFont Poppins { get; } = new("Poppins");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "Inter"
                or "Source Sans 3"
                or "Roboto"
                or "Open Sans"
                or "Lato"
                or "Noto Sans"
                or "IBM Plex Sans"
                or "Work Sans"
                or "Nunito Sans"
                or "Public Sans"
                or "Atkinson Hyperlegible"
                or "Fira Sans"
                or "Lexend"
                or "Montserrat"
                or "Poppins";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Inter</c></summary>
        public const string Inter = "Inter";

        /// <summary><c>Source Sans 3</c></summary>
        public const string SourceSans3 = "Source Sans 3";

        /// <summary><c>Roboto</c></summary>
        public const string Roboto = "Roboto";

        /// <summary><c>Open Sans</c></summary>
        public const string OpenSans = "Open Sans";

        /// <summary><c>Lato</c></summary>
        public const string Lato = "Lato";

        /// <summary><c>Noto Sans</c></summary>
        public const string NotoSans = "Noto Sans";

        /// <summary><c>IBM Plex Sans</c></summary>
        public const string IbmPlexSans = "IBM Plex Sans";

        /// <summary><c>Work Sans</c></summary>
        public const string WorkSans = "Work Sans";

        /// <summary><c>Nunito Sans</c></summary>
        public const string NunitoSans = "Nunito Sans";

        /// <summary><c>Public Sans</c></summary>
        public const string PublicSans = "Public Sans";

        /// <summary><c>Atkinson Hyperlegible</c></summary>
        public const string AtkinsonHyperlegible = "Atkinson Hyperlegible";

        /// <summary><c>Fira Sans</c></summary>
        public const string FiraSans = "Fira Sans";

        /// <summary><c>Lexend</c></summary>
        public const string Lexend = "Lexend";

        /// <summary><c>Montserrat</c></summary>
        public const string Montserrat = "Montserrat";

        /// <summary><c>Poppins</c></summary>
        public const string Poppins = "Poppins";
    }

    static StyleFont IStringEnum<StyleFont>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StyleFont(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
