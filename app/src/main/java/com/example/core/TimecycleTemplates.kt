package com.example.core

/**
 * Original synthetic GTA V-format `<timecycle_keyframe_data>` XML templates (13 slots).
 * Clearly labeled as built-in templates — no original game files are bundled.
 */
object TimecycleTemplates {

    val all: List<TimecycleTemplate> = listOf(
        TimecycleTemplate(
            id = "extrasunny",
            title = "EXTRASUNNY",
            subtitle = "Los Santos Golden Hour",
            filename = "template_extrasunny.xml",
            accentHex = 0xFFFFB347L,
            xmlContent = """
<?xml version="1.0" encoding="UTF-8"?>
<timecycle_keyframe_data version="1.000000">
  <cycle name="EXTRASUNNY" description="Template Bawaan Los Santos Cerah">
    <region name="GLOBAL">
      <sky_zenith_col_r>0.03 0.06 0.14 0.17 0.16 0.14 0.16 0.19 0.15 0.08 0.05 0.03 0.03</sky_zenith_col_r>
      <sky_zenith_col_g>0.05 0.10 0.25 0.36 0.42 0.43 0.39 0.30 0.18 0.11 0.08 0.05 0.04</sky_zenith_col_g>
      <sky_zenith_col_b>0.12 0.22 0.46 0.68 0.80 0.84 0.78 0.56 0.38 0.24 0.18 0.13 0.11</sky_zenith_col_b>

      <sky_azimuth_east_col_r>0.06 0.18 0.56 0.52 0.34 0.30 0.36 0.66 0.86 0.44 0.14 0.07 0.05</sky_azimuth_east_col_r>
      <sky_azimuth_east_col_g>0.09 0.16 0.38 0.56 0.59 0.61 0.59 0.48 0.41 0.22 0.12 0.08 0.07</sky_azimuth_east_col_g>
      <sky_azimuth_east_col_b>0.18 0.28 0.52 0.78 0.86 0.90 0.86 0.62 0.36 0.30 0.22 0.17 0.15</sky_azimuth_east_col_b>

      <sky_horizon_col_r>0.08 0.24 0.88 0.78 0.66 0.60 0.72 0.98 1.00 0.58 0.19 0.10 0.08</sky_horizon_col_r>
      <sky_horizon_col_g>0.11 0.20 0.52 0.69 0.78 0.81 0.76 0.56 0.42 0.26 0.15 0.11 0.09</sky_horizon_col_g>
      <sky_horizon_col_b>0.20 0.32 0.44 0.72 0.88 0.94 0.86 0.42 0.24 0.34 0.26 0.20 0.18</sky_horizon_col_b>

      <sky_sun_col_r>0.20 0.45 1.00 1.00 1.00 1.00 1.00 1.00 1.00 0.92 0.35 0.20 0.18</sky_sun_col_r>
      <sky_sun_col_g>0.25 0.40 0.74 0.86 0.94 0.97 0.92 0.74 0.52 0.44 0.30 0.24 0.22</sky_sun_col_g>
      <sky_sun_col_b>0.40 0.45 0.46 0.64 0.78 0.86 0.74 0.42 0.20 0.36 0.40 0.38 0.36</sky_sun_col_b>
      <sky_sun_disc_size>0.90 0.95 1.15 1.05 0.95 0.90 1.00 1.25 1.40 1.15 0.95 0.90 0.90</sky_sun_disc_size>
      <sky_sun_hdr>0.40 0.65 1.40 1.60 1.85 2.00 1.85 1.90 1.75 0.95 0.45 0.35 0.35</sky_sun_hdr>

      <sky_moon_col_r>0.74 0.78 0.82 0.85 0.85 0.85 0.85 0.85 0.82 0.78 0.74 0.74 0.74</sky_moon_col_r>
      <sky_moon_col_g>0.84 0.86 0.88 0.90 0.90 0.90 0.90 0.88 0.86 0.84 0.82 0.82 0.82</sky_moon_col_g>
      <sky_moon_col_b>1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00</sky_moon_col_b>

      <cloud_base_col_r>0.12 0.24 0.68 0.78 0.86 0.92 0.88 0.82 0.66 0.34 0.18 0.13 0.11</cloud_base_col_r>
      <cloud_base_col_g>0.16 0.26 0.56 0.78 0.88 0.94 0.88 0.64 0.44 0.26 0.18 0.16 0.15</cloud_base_col_g>
      <cloud_base_col_b>0.26 0.36 0.60 0.84 0.92 0.98 0.92 0.58 0.46 0.38 0.29 0.26 0.25</cloud_base_col_b>
      <cloud_edge_col_r>0.20 0.40 1.00 0.98 1.00 1.00 1.00 1.00 1.00 0.68 0.26 0.20 0.18</cloud_edge_col_r>
      <cloud_edge_col_g>0.24 0.36 0.78 0.92 0.98 1.00 0.95 0.78 0.54 0.38 0.26 0.23 0.21</cloud_edge_col_g>
      <cloud_edge_col_b>0.36 0.44 0.62 0.86 0.94 0.99 0.90 0.54 0.32 0.44 0.36 0.34 0.32</cloud_edge_col_b>
      <cloud_density>0.32 0.38 0.44 0.40 0.35 0.30 0.36 0.46 0.50 0.42 0.35 0.32 0.30</cloud_density>

      <fog_col_r>0.06 0.15 0.62 0.66 0.68 0.70 0.72 0.88 0.84 0.36 0.12 0.07 0.06</fog_col_r>
      <fog_col_g>0.09 0.16 0.46 0.68 0.76 0.82 0.78 0.60 0.46 0.24 0.13 0.10 0.09</fog_col_g>
      <fog_col_b>0.18 0.26 0.52 0.78 0.88 0.94 0.88 0.52 0.38 0.34 0.24 0.19 0.18</fog_col_b>
      <fog_density>0.26 0.34 0.38 0.30 0.22 0.18 0.22 0.32 0.38 0.34 0.28 0.26 0.25</fog_density>

      <light_dir_col_r>0.18 0.35 0.98 1.00 1.00 1.00 1.00 1.00 0.96 0.55 0.22 0.18 0.16</light_dir_col_r>
      <light_dir_col_g>0.24 0.34 0.68 0.86 0.94 0.97 0.92 0.70 0.48 0.32 0.24 0.22 0.21</light_dir_col_g>
      <light_dir_col_b>0.42 0.48 0.44 0.68 0.82 0.90 0.78 0.42 0.28 0.40 0.42 0.40 0.38</light_dir_col_b>

      <light_amb_down_col_r>0.08 0.12 0.28 0.34 0.38 0.40 0.38 0.36 0.30 0.16 0.10 0.08 0.08</light_amb_down_col_r>
      <light_amb_down_col_g>0.11 0.14 0.26 0.38 0.46 0.50 0.46 0.34 0.24 0.16 0.12 0.11 0.10</light_amb_down_col_g>
      <light_amb_down_col_b>0.20 0.24 0.34 0.48 0.60 0.66 0.58 0.40 0.30 0.26 0.22 0.20 0.19</light_amb_down_col_b>
      <light_artificial_ext_mult>1.00 0.90 0.45 0.10 0.00 0.00 0.00 0.20 0.55 0.88 1.00 1.00 1.00</light_artificial_ext_mult>

      <water_col_r>0.03 0.06 0.18 0.16 0.12 0.10 0.14 0.24 0.28 0.10 0.05 0.03 0.03</water_col_r>
      <water_col_g>0.07 0.11 0.22 0.32 0.38 0.42 0.38 0.26 0.20 0.12 0.08 0.07 0.06</water_col_g>
      <water_col_b>0.14 0.20 0.32 0.46 0.54 0.58 0.52 0.34 0.26 0.22 0.17 0.14 0.13</water_col_b>

      <postfx_exposure>0.05 0.05 0.08 0.05 0.00 0.00 0.02 0.06 0.08 0.06 0.04 0.04 0.04</postfx_exposure>
      <postfx_correct_contrast>1.06 1.04 1.05 1.03 1.02 1.00 1.04 1.08 1.12 1.10 1.08 1.06 1.06</postfx_correct_contrast>
      <postfx_saturation>1.02 1.00 1.10 1.08 1.06 1.04 1.08 1.16 1.22 1.12 1.04 1.02 1.02</postfx_saturation>
      <postfx_intensity_bloom>0.48 0.50 0.65 0.55 0.45 0.40 0.48 0.72 0.85 0.68 0.55 0.50 0.48</postfx_intensity_bloom>
      <reflection_tweak_template>P.PPPP P.PPPP 0.50 0.60 0.75 0.80 0.75 0.60 0.55 0.45 P.PPPP P.PPPP P.PPPP</reflection_tweak_template>
    </region>
  </cycle>
</timecycle_keyframe_data>
            """.trimIndent(),
        ),
        TimecycleTemplate(
            id = "clear_neon",
            title = "NEON_NIGHT",
            subtitle = "Twilight Magenta & Cyan",
            filename = "template_neon_night.xml",
            accentHex = 0xFFF72585L,
            xmlContent = """
<?xml version="1.0" encoding="UTF-8"?>
<timecycle_keyframe_data version="1.000000">
  <cycle name="NEON_NIGHT" description="Template Bawaan Malam Neon &amp; Twilight">
    <region name="GLOBAL">
      <sky_zenith_col_r>0.06 0.10 0.18 0.14 0.12 0.10 0.14 0.22 0.20 0.14 0.09 0.06 0.05</sky_zenith_col_r>
      <sky_zenith_col_g>0.03 0.06 0.14 0.24 0.34 0.38 0.30 0.16 0.09 0.05 0.04 0.03 0.03</sky_zenith_col_g>
      <sky_zenith_col_b>0.18 0.28 0.46 0.62 0.76 0.82 0.70 0.48 0.38 0.30 0.24 0.19 0.17</sky_zenith_col_b>

      <sky_azimuth_east_col_r>0.18 0.28 0.62 0.42 0.28 0.24 0.34 0.72 0.84 0.48 0.26 0.20 0.17</sky_azimuth_east_col_r>
      <sky_azimuth_east_col_g>0.06 0.12 0.26 0.44 0.56 0.62 0.50 0.24 0.16 0.10 0.08 0.06 0.06</sky_azimuth_east_col_g>
      <sky_azimuth_east_col_b>0.36 0.44 0.64 0.78 0.88 0.94 0.84 0.68 0.58 0.48 0.40 0.36 0.34</sky_azimuth_east_col_b>

      <sky_horizon_col_r>0.26 0.38 0.92 0.62 0.46 0.40 0.58 0.96 0.98 0.62 0.38 0.28 0.24</sky_horizon_col_r>
      <sky_horizon_col_g>0.10 0.18 0.34 0.58 0.72 0.78 0.62 0.28 0.18 0.14 0.12 0.10 0.09</sky_horizon_col_g>
      <sky_horizon_col_b>0.48 0.56 0.66 0.82 0.92 0.96 0.86 0.66 0.58 0.54 0.50 0.48 0.46</sky_horizon_col_b>

      <sky_sun_col_r>0.40 0.65 1.00 0.96 0.95 0.96 0.98 1.00 1.00 0.88 0.48 0.36 0.34</sky_sun_col_r>
      <sky_sun_col_g>0.24 0.32 0.50 0.76 0.88 0.94 0.82 0.42 0.26 0.22 0.22 0.22 0.22</sky_sun_col_g>
      <sky_sun_col_b>0.72 0.70 0.78 0.88 0.92 0.98 0.92 0.72 0.68 0.70 0.74 0.72 0.70</sky_sun_col_b>
      <sky_sun_disc_size>0.90 1.00 1.25 1.05 0.95 0.90 1.05 1.35 1.50 1.20 0.95 0.90 0.90</sky_sun_disc_size>
      <sky_sun_hdr>0.60 0.85 1.60 1.50 1.70 1.85 1.75 1.95 1.90 1.15 0.75 0.60 0.58</sky_sun_hdr>

      <sky_moon_col_r>0.62 0.66 0.74 0.82 0.86 0.88 0.86 0.80 0.74 0.68 0.64 0.62 0.62</sky_moon_col_r>
      <sky_moon_col_g>0.88 0.90 0.92 0.94 0.96 0.96 0.94 0.92 0.90 0.88 0.88 0.88 0.88</sky_moon_col_g>
      <sky_moon_col_b>1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00 1.00</sky_moon_col_b>

      <cloud_base_col_r>0.22 0.30 0.68 0.66 0.76 0.84 0.76 0.78 0.68 0.42 0.28 0.22 0.20</cloud_base_col_r>
      <cloud_base_col_g>0.12 0.18 0.38 0.64 0.80 0.88 0.76 0.38 0.24 0.18 0.14 0.12 0.11</cloud_base_col_g>
      <cloud_base_col_b>0.44 0.48 0.68 0.84 0.94 0.98 0.90 0.68 0.58 0.48 0.44 0.42 0.42</cloud_base_col_b>
      <cloud_edge_col_r>0.38 0.52 0.98 0.88 0.94 0.98 0.95 1.00 0.98 0.72 0.46 0.38 0.36</cloud_edge_col_r>
      <cloud_edge_col_g>0.20 0.28 0.48 0.80 0.92 0.98 0.86 0.48 0.32 0.26 0.22 0.20 0.19</cloud_edge_col_g>
      <cloud_edge_col_b>0.72 0.74 0.82 0.96 0.98 1.00 0.94 0.80 0.78 0.74 0.72 0.70 0.70</cloud_edge_col_b>
      <cloud_density>0.46 0.50 0.52 0.40 0.34 0.32 0.38 0.52 0.56 0.52 0.48 0.46 0.46</cloud_density>

      <fog_col_r>0.14 0.22 0.56 0.52 0.56 0.60 0.60 0.76 0.70 0.38 0.20 0.14 0.12</fog_col_r>
      <fog_col_g>0.10 0.16 0.34 0.56 0.72 0.78 0.66 0.34 0.22 0.18 0.14 0.11 0.10</fog_col_g>
      <fog_col_b>0.34 0.42 0.64 0.78 0.88 0.94 0.84 0.66 0.58 0.46 0.38 0.34 0.32</fog_col_b>
      <fog_density>0.34 0.38 0.42 0.28 0.20 0.18 0.24 0.38 0.42 0.38 0.35 0.34 0.34</fog_density>

      <light_dir_col_r>0.26 0.40 0.92 0.96 0.98 1.00 0.96 0.98 0.92 0.56 0.30 0.24 0.22</light_dir_col_r>
      <light_dir_col_g>0.24 0.28 0.48 0.78 0.90 0.96 0.82 0.44 0.30 0.24 0.22 0.22 0.22</light_dir_col_g>
      <light_dir_col_b>0.64 0.64 0.74 0.88 0.94 0.98 0.90 0.72 0.66 0.62 0.60 0.62 0.62</light_dir_col_b>

      <light_amb_down_col_r>0.14 0.18 0.32 0.30 0.34 0.38 0.34 0.38 0.34 0.22 0.16 0.14 0.14</light_amb_down_col_r>
      <light_amb_down_col_g>0.10 0.14 0.22 0.34 0.44 0.48 0.40 0.22 0.18 0.14 0.12 0.10 0.10</light_amb_down_col_g>
      <light_amb_down_col_b>0.32 0.36 0.46 0.50 0.60 0.66 0.58 0.46 0.42 0.38 0.34 0.32 0.30</light_amb_down_col_b>
      <light_artificial_ext_mult>1.25 1.10 0.65 0.20 0.05 0.00 0.10 0.45 0.85 1.15 1.25 1.28 1.25</light_artificial_ext_mult>

      <water_col_r>0.08 0.12 0.28 0.16 0.12 0.10 0.14 0.32 0.34 0.18 0.11 0.08 0.08</water_col_r>
      <water_col_g>0.10 0.14 0.24 0.32 0.40 0.44 0.36 0.20 0.16 0.14 0.12 0.10 0.09</water_col_g>
      <water_col_b>0.26 0.32 0.46 0.52 0.58 0.64 0.56 0.48 0.44 0.38 0.32 0.28 0.26</water_col_b>

      <postfx_exposure>0.12 0.10 0.12 0.04 0.00 0.00 0.04 0.10 0.14 0.14 0.12 0.12 0.12</postfx_exposure>
      <postfx_correct_contrast>1.16 1.14 1.12 1.06 1.04 1.02 1.06 1.14 1.18 1.18 1.16 1.16 1.16</postfx_correct_contrast>
      <postfx_saturation>1.28 1.24 1.22 1.12 1.08 1.06 1.12 1.28 1.34 1.32 1.28 1.28 1.26</postfx_saturation>
      <postfx_intensity_bloom>0.95 0.88 0.82 0.58 0.48 0.44 0.56 0.92 1.10 1.05 0.98 0.95 0.95</postfx_intensity_bloom>
    </region>
  </cycle>
</timecycle_keyframe_data>
            """.trimIndent(),
        ),
        TimecycleTemplate(
            id = "foggy_coast",
            title = "FOGGY_COAST",
            subtitle = "Kabut Pesisir & Laut",
            filename = "template_foggy_coast.xml",
            accentHex = 0xFF4CC9F0L,
            xmlContent = """
<?xml version="1.0" encoding="UTF-8"?>
<timecycle_keyframe_data version="1.000000">
  <cycle name="FOGGY_COAST" description="Template Bawaan Kabut Pesisir">
    <region name="GLOBAL">
      <sky_zenith_col_r>0.06 0.10 0.22 0.30 0.36 0.40 0.36 0.30 0.22 0.14 0.09 0.07 0.06</sky_zenith_col_r>
      <sky_zenith_col_g>0.10 0.16 0.30 0.40 0.46 0.50 0.46 0.38 0.28 0.19 0.14 0.11 0.10</sky_zenith_col_g>
      <sky_zenith_col_b>0.14 0.20 0.36 0.48 0.56 0.60 0.56 0.46 0.34 0.24 0.18 0.15 0.14</sky_zenith_col_b>

      <sky_azimuth_east_col_r>0.10 0.18 0.38 0.48 0.52 0.56 0.52 0.48 0.38 0.24 0.14 0.11 0.10</sky_azimuth_east_col_r>
      <sky_azimuth_east_col_g>0.14 0.22 0.44 0.56 0.62 0.66 0.62 0.54 0.42 0.28 0.18 0.15 0.14</sky_azimuth_east_col_g>
      <sky_azimuth_east_col_b>0.18 0.28 0.50 0.62 0.68 0.72 0.68 0.58 0.46 0.34 0.23 0.19 0.18</sky_azimuth_east_col_b>

      <sky_horizon_col_r>0.14 0.24 0.52 0.62 0.66 0.70 0.66 0.62 0.50 0.30 0.18 0.15 0.14</sky_horizon_col_r>
      <sky_horizon_col_g>0.18 0.28 0.56 0.68 0.74 0.78 0.74 0.64 0.52 0.34 0.22 0.19 0.18</sky_horizon_col_g>
      <sky_horizon_col_b>0.22 0.32 0.60 0.72 0.78 0.82 0.78 0.66 0.56 0.38 0.27 0.23 0.22</sky_horizon_col_b>

      <sky_sun_col_r>0.30 0.42 0.74 0.86 0.90 0.92 0.88 0.82 0.72 0.48 0.34 0.30 0.30</sky_sun_col_r>
      <sky_sun_col_g>0.34 0.46 0.76 0.88 0.92 0.94 0.90 0.82 0.70 0.50 0.38 0.34 0.34</sky_sun_col_g>
      <sky_sun_col_b>0.40 0.52 0.78 0.90 0.94 0.96 0.92 0.80 0.68 0.54 0.44 0.40 0.40</sky_sun_col_b>
      <sky_sun_disc_size>0.95 1.10 1.40 1.25 1.15 1.10 1.20 1.35 1.45 1.25 1.05 0.95 0.95</sky_sun_disc_size>
      <sky_sun_hdr>0.30 0.40 0.70 0.90 1.00 1.05 0.95 0.80 0.65 0.42 0.32 0.30 0.30</sky_sun_hdr>

      <sky_moon_col_r>0.68 0.72 0.76 0.80 0.82 0.84 0.82 0.80 0.76 0.72 0.70 0.68 0.68</sky_moon_col_r>
      <sky_moon_col_g>0.78 0.80 0.84 0.86 0.88 0.90 0.88 0.86 0.84 0.80 0.78 0.78 0.78</sky_moon_col_g>
      <sky_moon_col_b>0.86 0.88 0.90 0.92 0.94 0.95 0.94 0.92 0.90 0.88 0.86 0.86 0.86</sky_moon_col_b>

      <cloud_base_col_r>0.16 0.24 0.48 0.58 0.64 0.68 0.64 0.56 0.46 0.28 0.20 0.17 0.16</cloud_base_col_r>
      <cloud_base_col_g>0.20 0.28 0.52 0.64 0.70 0.74 0.70 0.60 0.50 0.32 0.24 0.21 0.20</cloud_base_col_g>
      <cloud_base_col_b>0.24 0.34 0.56 0.68 0.74 0.78 0.74 0.62 0.52 0.36 0.28 0.25 0.24</cloud_base_col_b>
      <cloud_edge_col_r>0.24 0.34 0.66 0.76 0.82 0.86 0.82 0.74 0.62 0.40 0.28 0.25 0.24</cloud_edge_col_r>
      <cloud_edge_col_g>0.28 0.38 0.70 0.80 0.86 0.90 0.86 0.76 0.64 0.44 0.32 0.29 0.28</cloud_edge_col_g>
      <cloud_edge_col_b>0.32 0.42 0.74 0.84 0.90 0.94 0.90 0.78 0.66 0.48 0.36 0.33 0.32</cloud_edge_col_b>
      <cloud_density>0.72 0.78 0.82 0.76 0.70 0.66 0.72 0.78 0.82 0.78 0.74 0.72 0.72</cloud_density>

      <fog_col_r>0.14 0.24 0.50 0.60 0.66 0.70 0.66 0.60 0.48 0.30 0.18 0.15 0.14</fog_col_r>
      <fog_col_g>0.18 0.28 0.56 0.68 0.74 0.78 0.74 0.64 0.52 0.34 0.22 0.19 0.18</fog_col_g>
      <fog_col_b>0.22 0.32 0.60 0.72 0.78 0.82 0.78 0.68 0.56 0.38 0.26 0.23 0.22</fog_col_b>
      <fog_density>0.78 0.84 0.88 0.80 0.72 0.66 0.72 0.78 0.84 0.82 0.80 0.78 0.78</fog_density>

      <light_dir_col_r>0.22 0.30 0.58 0.70 0.76 0.80 0.76 0.68 0.56 0.38 0.26 0.22 0.22</light_dir_col_r>
      <light_dir_col_g>0.26 0.34 0.62 0.74 0.80 0.84 0.80 0.70 0.58 0.42 0.30 0.26 0.26</light_dir_col_g>
      <light_dir_col_b>0.32 0.40 0.66 0.78 0.84 0.88 0.84 0.72 0.60 0.46 0.36 0.32 0.32</light_dir_col_b>

      <light_amb_down_col_r>0.12 0.16 0.30 0.38 0.44 0.46 0.42 0.36 0.28 0.20 0.14 0.12 0.12</light_amb_down_col_r>
      <light_amb_down_col_g>0.15 0.20 0.34 0.44 0.50 0.52 0.48 0.40 0.32 0.24 0.18 0.15 0.15</light_amb_down_col_g>
      <light_amb_down_col_b>0.18 0.24 0.38 0.48 0.54 0.58 0.52 0.44 0.36 0.28 0.22 0.19 0.18</light_amb_down_col_b>
      <light_artificial_ext_mult>1.10 1.00 0.70 0.35 0.20 0.15 0.20 0.45 0.75 0.98 1.08 1.10 1.10</light_artificial_ext_mult>

      <water_col_r>0.08 0.12 0.24 0.28 0.30 0.32 0.30 0.26 0.22 0.14 0.10 0.08 0.08</water_col_r>
      <water_col_g>0.12 0.18 0.30 0.38 0.42 0.44 0.42 0.34 0.28 0.18 0.14 0.12 0.12</water_col_g>
      <water_col_b>0.16 0.22 0.36 0.44 0.48 0.50 0.48 0.40 0.32 0.22 0.18 0.16 0.16</water_col_b>

      <postfx_exposure>0.00 0.02 0.05 0.02 0.00 0.00 0.00 0.04 0.04 0.02 0.00 0.00 0.00</postfx_exposure>
      <postfx_correct_contrast>0.92 0.92 0.94 0.92 0.92 0.90 0.92 0.94 0.95 0.94 0.92 0.92 0.92</postfx_correct_contrast>
      <postfx_saturation>0.68 0.70 0.74 0.76 0.78 0.78 0.76 0.74 0.72 0.70 0.68 0.68 0.68</postfx_saturation>
      <postfx_intensity_bloom>0.55 0.60 0.72 0.65 0.58 0.54 0.58 0.68 0.74 0.66 0.58 0.55 0.55</postfx_intensity_bloom>
    </region>
  </cycle>
</timecycle_keyframe_data>
            """.trimIndent(),
        ),
        TimecycleTemplate(
            id = "smog_sunset",
            title = "SMOG_SUNSET",
            subtitle = "Senja Jingga Sinematik",
            filename = "template_smog_sunset.xml",
            accentHex = 0xFFFF6B35L,
            xmlContent = """
<?xml version="1.0" encoding="UTF-8"?>
<timecycle_keyframe_data version="1.000000">
  <cycle name="SMOG_SUNSET" description="Template Bawaan Senja Jingga Dramatis">
    <region name="GLOBAL">
      <sky_zenith_col_r>0.08 0.16 0.34 0.30 0.24 0.22 0.28 0.42 0.38 0.22 0.12 0.08 0.07</sky_zenith_col_r>
      <sky_zenith_col_g>0.05 0.10 0.20 0.30 0.38 0.40 0.34 0.20 0.12 0.09 0.07 0.05 0.05</sky_zenith_col_g>
      <sky_zenith_col_b>0.09 0.14 0.24 0.44 0.58 0.62 0.48 0.24 0.16 0.14 0.11 0.09 0.08</sky_zenith_col_b>

      <sky_azimuth_east_col_r>0.14 0.32 0.78 0.66 0.54 0.50 0.62 0.92 0.96 0.58 0.24 0.15 0.13</sky_azimuth_east_col_r>
      <sky_azimuth_east_col_g>0.09 0.18 0.38 0.52 0.58 0.60 0.50 0.38 0.26 0.18 0.12 0.09 0.08</sky_azimuth_east_col_g>
      <sky_azimuth_east_col_b>0.12 0.18 0.28 0.50 0.64 0.68 0.50 0.22 0.14 0.16 0.14 0.12 0.11</sky_azimuth_east_col_b>

      <sky_horizon_col_r>0.22 0.44 0.98 0.88 0.78 0.74 0.88 1.00 1.00 0.72 0.34 0.22 0.20</sky_horizon_col_r>
      <sky_horizon_col_g>0.12 0.22 0.48 0.62 0.70 0.72 0.58 0.36 0.22 0.18 0.14 0.12 0.11</sky_horizon_col_g>
      <sky_horizon_col_b>0.14 0.20 0.24 0.46 0.60 0.64 0.38 0.14 0.08 0.16 0.16 0.14 0.13</sky_horizon_col_b>

      <sky_sun_col_r>0.35 0.62 1.00 1.00 1.00 1.00 1.00 1.00 1.00 0.95 0.48 0.32 0.30</sky_sun_col_r>
      <sky_sun_col_g>0.22 0.34 0.60 0.76 0.86 0.88 0.74 0.48 0.30 0.26 0.24 0.20 0.20</sky_sun_col_g>
      <sky_sun_col_b>0.18 0.22 0.28 0.48 0.62 0.68 0.42 0.18 0.10 0.16 0.18 0.18 0.18</sky_sun_col_b>
      <sky_sun_disc_size>1.00 1.15 1.45 1.20 1.10 1.05 1.25 1.55 1.75 1.35 1.05 1.00 1.00</sky_sun_disc_size>
      <sky_sun_hdr>0.45 0.70 1.55 1.65 1.75 1.85 1.90 2.20 2.15 1.10 0.55 0.45 0.42</sky_sun_hdr>

      <sky_moon_col_r>0.88 0.88 0.90 0.90 0.90 0.90 0.90 0.90 0.90 0.88 0.88 0.88 0.88</sky_moon_col_r>
      <sky_moon_col_g>0.74 0.76 0.80 0.82 0.84 0.84 0.82 0.80 0.78 0.76 0.74 0.74 0.74</sky_moon_col_g>
      <sky_moon_col_b>0.68 0.70 0.74 0.76 0.78 0.80 0.76 0.74 0.70 0.68 0.68 0.68 0.68</sky_moon_col_b>

      <cloud_base_col_r>0.24 0.40 0.84 0.80 0.82 0.84 0.86 0.92 0.78 0.44 0.28 0.24 0.22</cloud_base_col_r>
      <cloud_base_col_g>0.16 0.24 0.48 0.62 0.70 0.74 0.60 0.40 0.28 0.22 0.18 0.16 0.15</cloud_base_col_g>
      <cloud_base_col_b>0.18 0.22 0.34 0.52 0.62 0.68 0.46 0.24 0.18 0.20 0.18 0.18 0.17</cloud_base_col_b>
      <cloud_edge_col_r>0.36 0.58 1.00 0.98 1.00 1.00 1.00 1.00 1.00 0.74 0.42 0.36 0.34</cloud_edge_col_r>
      <cloud_edge_col_g>0.24 0.34 0.64 0.78 0.88 0.90 0.74 0.52 0.34 0.28 0.24 0.22 0.22</cloud_edge_col_g>
      <cloud_edge_col_b>0.22 0.26 0.36 0.56 0.68 0.74 0.46 0.20 0.12 0.20 0.22 0.22 0.22</cloud_edge_col_b>
      <cloud_density>0.38 0.44 0.52 0.46 0.40 0.38 0.46 0.58 0.62 0.50 0.42 0.38 0.38</cloud_density>

      <fog_col_r>0.20 0.34 0.80 0.78 0.76 0.76 0.82 0.96 0.88 0.48 0.26 0.20 0.18</fog_col_r>
      <fog_col_g>0.12 0.20 0.46 0.58 0.66 0.68 0.56 0.38 0.26 0.20 0.14 0.12 0.11</fog_col_g>
      <fog_col_b>0.14 0.20 0.32 0.48 0.58 0.62 0.42 0.20 0.14 0.18 0.16 0.14 0.13</fog_col_b>
      <fog_density>0.46 0.52 0.56 0.44 0.38 0.34 0.42 0.54 0.60 0.54 0.48 0.46 0.46</fog_density>

      <light_dir_col_r>0.30 0.50 1.00 1.00 1.00 1.00 1.00 1.00 0.98 0.64 0.34 0.28 0.28</light_dir_col_r>
      <light_dir_col_g>0.20 0.30 0.58 0.76 0.86 0.88 0.72 0.44 0.28 0.26 0.22 0.20 0.20</light_dir_col_g>
      <light_dir_col_b>0.20 0.24 0.28 0.48 0.62 0.68 0.40 0.18 0.12 0.20 0.20 0.20 0.20</light_dir_col_b>

      <light_amb_down_col_r>0.14 0.22 0.38 0.38 0.40 0.42 0.42 0.44 0.36 0.22 0.16 0.14 0.14</light_amb_down_col_r>
      <light_amb_down_col_g>0.10 0.14 0.26 0.34 0.40 0.42 0.36 0.24 0.18 0.14 0.11 0.10 0.10</light_amb_down_col_g>
      <light_amb_down_col_b>0.12 0.16 0.24 0.36 0.44 0.46 0.34 0.20 0.16 0.16 0.13 0.12 0.12</light_amb_down_col_b>
      <light_artificial_ext_mult>1.05 0.95 0.55 0.18 0.05 0.05 0.10 0.35 0.72 0.95 1.05 1.08 1.05</light_artificial_ext_mult>

      <water_col_r>0.10 0.18 0.34 0.28 0.22 0.20 0.28 0.42 0.40 0.20 0.12 0.10 0.09</water_col_r>
      <water_col_g>0.07 0.11 0.20 0.28 0.32 0.34 0.26 0.20 0.14 0.11 0.08 0.07 0.07</water_col_g>
      <water_col_b>0.10 0.14 0.22 0.34 0.40 0.42 0.28 0.16 0.12 0.13 0.11 0.10 0.09</water_col_b>

      <postfx_exposure>0.08 0.06 0.10 0.04 0.00 0.00 0.04 0.10 0.12 0.10 0.08 0.08 0.08</postfx_exposure>
      <postfx_correct_contrast>1.10 1.08 1.08 1.06 1.04 1.04 1.08 1.14 1.16 1.12 1.10 1.10 1.10</postfx_correct_contrast>
      <postfx_saturation>1.18 1.14 1.22 1.16 1.10 1.08 1.16 1.28 1.32 1.22 1.18 1.18 1.16</postfx_saturation>
      <postfx_intensity_bloom>0.65 0.70 0.85 0.68 0.56 0.52 0.68 0.96 1.12 0.82 0.68 0.65 0.65</postfx_intensity_bloom>
    </region>
  </cycle>
</timecycle_keyframe_data>
            """.trimIndent(),
        ),
    )

    val defaultTemplate: TimecycleTemplate get() = all.first()
}
